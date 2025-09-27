package com.sathya.restapi.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sathya.restapi.exception.EmployeeNotFoundException;
import com.sathya.restapi.exception.IllegalDeptArgumentException;
import com.sathya.restapi.models.Employee;
import com.sathya.restapi.repository.EmployeeRepository;

@Service
public class EmployeeService {
@Autowired
EmployeeRepository employeeRepository;
public Employee saveEmployeeData(Employee employee) {

    // 1. Validate Department
    String dept = employee.getDept();
    if (dept == null || dept.isBlank()) {
        throw new RuntimeException("Department cannot be null or empty");
    }

    if (!(dept.equalsIgnoreCase("HR") || dept.equalsIgnoreCase("Dev") || dept.equalsIgnoreCase("Test"))) {
        throw new IllegalDeptArgumentException("dept is not valid");
    }

    if (!Character.isUpperCase(dept.charAt(0))) {
        throw new RuntimeException("Department must start with a capital letter");
    }

    // 2. Salary Rules
    double salary = employee.getSalary();
    if (salary > 30000) {
        salary = salary + (salary * 0.10); // 10% bonus
    }

    double pf = salary * 0.05;
    double tax = salary * 0.30;

    employee.setSalary(salary);
//    employee.setPf(pf);
//    employee.setTax(tax);

    // 3. Gender Normalization
    String gender = employee.getGender();
    if (gender != null) {
        if (gender.equalsIgnoreCase("male")) {
            employee.setGender("M");
        } else if (gender.equalsIgnoreCase("female")) {
            employee.setGender("F");
        } else {
            throw new RuntimeException("Invalid gender: only male/female allowed");
        }
    }

    return employeeRepository.save(employee);
}
public List<Employee> getAllEmployees() {
	List<Employee> employees=employeeRepository.findAll();
	return employees;
}
public Employee getEmployeeById(Long id) {
	Optional<Employee> optionalEmp=employeeRepository.findById(id);
	return optionalEmp.orElseThrow(() -> new EmployeeNotFoundException("the employee id is "+id +"not available"));
}
public void deleteEmployeeById(Long id) {
	
	if(employeeRepository.existsById(id)) {
		employeeRepository.deleteById(id);
	}
	else
	{
		throw new EmployeeNotFoundException("no id data found");
	}
}
public Employee updatedEmployeeById(Long id, Employee updatedEmployeeData) {
	//based on id ,we find the id
	Optional<Employee> optionalEmployee = employeeRepository.findById(id);
	Employee existingEmployee=optionalEmployee.orElseThrow(() -> new EmployeeNotFoundException("Employee data with id"+id+"is not available"));
	// update the existing data with updated data
	existingEmployee.setName(updatedEmployeeData.getName());
	existingEmployee.setSalary(updatedEmployeeData.getSalary());
	existingEmployee.setDept(updatedEmployeeData.getDept());
	existingEmployee.setGender(updatedEmployeeData.getGender());
	
	//save the updata data
	return employeeRepository.save(existingEmployee);
}


public Employee updateEmployee(Long id,Map<String,Object> updateEmployee) {
	Optional<Employee> optionalEmployee = employeeRepository.findById(id);
	
	Employee existEmployee=optionalEmployee.orElseThrow(()-> new EmployeeNotFoundException("Employee with id is not found"));
	
	updateEmployee.forEach((k,v) -> {
	
			switch(k)
			{
			case "name":
				existEmployee.setName((String)v);
				break;
				
			case "salary":
				existEmployee.setSalary((Double)v);
				break;
				
			case "dept":
				existEmployee.setDept((String)v);
				break;
				
			case "gender":
				existEmployee.setGender((String)v);
				break;
			default:
					throw new IllegalArgumentException("argument is not available");
				
			}	
	});
	return employeeRepository.save(existEmployee);
}
public List<Employee> saveAllEmployees(List<Employee> employees) {
	List<Employee> createdEmployees=employeeRepository.saveAll(employees);
	return createdEmployees;
}
public Long getEmployeesCount() {
	Long employeeCount=employeeRepository.count();
	return employeeCount;
}
public void deleteAllEmployees() {
	employeeRepository.deleteAll();
	
}       
}
