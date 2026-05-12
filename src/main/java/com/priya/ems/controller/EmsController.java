package com.priya.ems.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/employee")
public class EmsController {

	private final JdbcTemplate jdbcTemplate;
	
	public EmsController(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate=jdbcTemplate;
	}
	
	@GetMapping("/test")
	public String test() {
		
		return "Employee Management System is running!";
	}
	
	@GetMapping("/getallemployees")
	public List<Employee> all() {
		
		String sql = "SELECT id, name, department, designation, salary, email FROM employees ORDER BY id";
			return jdbcTemplate.query(sql, (resultSet, rowNum) -> new Employee(
					resultSet.getLong("id"),
					resultSet.getString("name"),
					resultSet.getString("department"),
					resultSet.getString("designation"),
					resultSet.getInt("salary"),
					resultSet.getString("email")));
	}
	
	@PostMapping("/createemployee")
	public ResponseEntity<String> createEmployee(@RequestBody Employee employee){
		String sql = "INSERT INTO employees (name, department, designation, salary, email) VALUES (?, ?, ?, ?, ?)";
		int rows = jdbcTemplate.update(sql, employee.name(), employee.department(), employee.designation(), employee.salary(), employee.email());
		
		if (rows>0) {
			return ResponseEntity.status(HttpStatus.CREATED).body("Employee created successfully");
		}
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Employee creation failed");
	}
	
	public record Employee(Long id, String name, String department, String designation, Integer salary, String email) {
		
	}
}
