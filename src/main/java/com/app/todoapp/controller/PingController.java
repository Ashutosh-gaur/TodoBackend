package com.app.todoapp.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PingController {
	 @Autowired
	    private JdbcTemplate jdbcTemplate;

	    @GetMapping("/ping")
	    public ResponseEntity<Map<String,Object>> ping() {
	        jdbcTemplate.queryForObject("SELECT 1", Integer.class);
	        
	        Map<String,Object>response=new HashMap<>();
	        response.put("status", "alive");
	        return new ResponseEntity<Map<String, Object>>(response,HttpStatus.OK);
	    }

}
