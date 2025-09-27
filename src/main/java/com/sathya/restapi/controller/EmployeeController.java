package com.sathya.restapi.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sathya.restapi.models.Employee;
import com.sathya.restapi.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
//@GetMapping("/greet")
//public String greeting()
//{
//	return "Welcome to Rest Api's...";
//}

@Autowired
EmployeeService employeeService;
@PostMapping("/save")
public ResponseEntity<Employee> saveEmployee(@RequestBody @Valid Employee employee)
{
	
	Employee savedEmployee=employeeService.saveEmployeeData(employee);
	 return ResponseEntity.status(HttpStatus.CREATED)
			 .header("info","data saved sucessfully")
			 .body(savedEmployee);
}


@GetMapping("/getall")
public ResponseEntity<List<Employee>> getEmployees()
{
	List<Employee> employees=employeeService.getAllEmployees();
	return ResponseEntity.status(HttpStatus.OK)
							.header("info", "data retrieved successfully")
							.body(employees);
}


@GetMapping("/{id}")

public  ResponseEntity<Employee> getEmployeeById(@PathVariable("id") Long id)
{
	Employee employee=employeeService.getEmployeeById(id);
	return ResponseEntity.ok(employee);
}


@DeleteMapping("/{id}")
public  ResponseEntity<Void> deleteById(@PathVariable("id") Long id)
{
	employeeService.deleteEmployeeById(id);
	return ResponseEntity.noContent().build();
}


@PutMapping("/{id}")
public ResponseEntity<Employee> updateEmployee(@PathVariable("id") Long id,@RequestBody Employee updatedEmployeeData)
{
	Employee employee=employeeService.updatedEmployeeById(id,updatedEmployeeData);
	return ResponseEntity.status(HttpStatus.OK)
			.header("info","data updated successfully")
			.body(employee);
}

@PatchMapping("/{id}")
public ResponseEntity<Employee> setEmployee(@PathVariable ("id") Long id,@RequestBody Map<String,Object> updateEmployee)
{
	Employee employee=employeeService.updateEmployee(id,updateEmployee);
	return ResponseEntity.status(HttpStatus.OK)
			.header("info","data updated successfully")
			.body(employee);
}

@PostMapping("/saveAll")

public ResponseEntity<List<Employee>> createAllEmployees(@RequestBody List<Employee> employees)
{
	List<Employee> savedEmployees=employeeService.saveAllEmployees(employees);
	return ResponseEntity.status(HttpStatus.CREATED)
			.header("info", "data retrieved successfully")
			.body(savedEmployees);
}
@GetMapping("/count")
public ResponseEntity<Long> getAllEmployees()
{
	Long count=employeeService.getEmployeesCount();
	return ResponseEntity.status(HttpStatus.OK)
			.header("info", "count retreived successfully")
			.body(count);
}

@DeleteMapping("/deleteAll")
public ResponseEntity<Void> deleteAllEmployees()
{
	employeeService.deleteAllEmployees();
	return ResponseEntity.noContent().build();
}
}
