package com.example.demo;

import java.util.List;
import org.springframework.stereotype.Service;
import com.example.demo.Employee;
import com.example.demo.EmployeeRepository;

@Service
public class EmployeeService {

	private final EmployeeRepository repo;

	public EmployeeService(EmployeeRepository repo) {
		this.repo = repo;
	}

// CREATE
	public Employee create(Employee emp) {
		int sal;
		String d = emp.getDesignation();

		if (d.equalsIgnoreCase("Programmer"))
			sal = 20000;
		else if (d.equalsIgnoreCase("Manager"))
			sal = 25000;
		else if (d.equalsIgnoreCase("TeamLead"))
			sal = 15000;
		else
			throw new RuntimeException("Invalid Designation");

		emp.setSalary(sal);
		return repo.save(emp);
	}

//DISPLAY
	public List<Employee> getAll() {
		return repo.findAll();
	}

//RAISE SALARY
	public String raiseSalary(String name, int percent) {
		if (percent < 1 || percent > 10)
			return "Invalid Percentage";

		List<Employee> list = repo.findByName(name);
		if (list.isEmpty())
			return "Employee not found";

		for (Employee e : list) {
			int newSal = e.getSalary() + (e.getSalary() * percent / 100);
			e.setSalary(newSal);
			repo.save(e);
		}
		return "Salary Updated Successfully";
	}
}
