package com.example.demo;
//package com.example.demo.repository;


import com.example.demo.Employee;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;


public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
List<Employee> findByName(String name);
}