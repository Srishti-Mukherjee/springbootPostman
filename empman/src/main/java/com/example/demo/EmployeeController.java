package com.example.demo;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.example.demo.Employee;
import com.example.demo.EmployeeService;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

	private final EmployeeService service;

	public EmployeeController(EmployeeService service) {
		this.service = service;
	}

// 1. CREATE
	@PostMapping
	public Employee create(@RequestBody Employee emp) {
		return service.create(emp);
	}

//2. DISPLAY
	@GetMapping
	public List<Employee> display() {
		return service.getAll();
	}

//3. RAISE SALARY
	@PutMapping("/raise")
	public String raiseSalary(@RequestParam String name, @RequestParam int percent) {
		return service.raiseSalary(name, percent);
	}
}