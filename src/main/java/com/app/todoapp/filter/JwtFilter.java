package com.app.todoapp.filter;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.app.todoapp.service.MyUserDetails;
import com.app.todoapp.service.UserDetailsServiceImpl;
import com.app.todoapp.utils.JwtUtils;

@Component
public class JwtFilter extends OncePerRequestFilter {

	@Autowired
	UserDetailsServiceImpl userDetailsService;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {

		try {

			String header = request.getHeader("Authorization");

			if (header == null || !header.startsWith("Bearer ")) {
				filterChain.doFilter(request, response);
				return;
			}

			String token = null;
			String username = null;

			token = header.substring(7);

			if (token.trim().isEmpty() || !token.contains(".")) {
				filterChain.doFilter(request, response);
				return;
			}

			if (header != null && header.startsWith("Bearer")) {

				username = JwtUtils.getUserName(token);

			}
//			 Agar username mila aur user pehle se authenticate nahi hai
			if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {

				UserDetails userDetails = userDetailsService.loadUserByUsername(username);

//				 Token valid hai ya nahi check karo
				if (JwtUtils.validateToken(token, userDetails)) {

					UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(userDetails,
							null, userDetails.getAuthorities());

					authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

//					 Security context me authentication set karo
					SecurityContextHolder.getContext().setAuthentication(authToken);

				}

			}

			filterChain.doFilter(request, response);
			return;

		} catch (Exception e) {

			response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
			response.getWriter().write("Authentication Error: " + e.getMessage());

		}

	}
}
