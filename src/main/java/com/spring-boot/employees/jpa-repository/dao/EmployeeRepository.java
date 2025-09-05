package com.springboot.employees.demoemployees.dao;

import com.springboot.employees.demoemployees.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;


public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
}
