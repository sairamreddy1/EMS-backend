package com.javaguides.ems.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.javaguides.ems.dto.EmployeeDto;
import com.javaguides.ems.service.EmployeeService;

import lombok.AllArgsConstructor;

@CrossOrigin("*")
@AllArgsConstructor
@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
	@Autowired
	private EmployeeService employeeService;
	
	 @PostMapping("/add-employee")
	 public ResponseEntity<EmployeeDto> createEmployee(@RequestBody EmployeeDto employeeDto){
		EmployeeDto savedEmployee = employeeService.createEmployee(employeeDto);
		return new ResponseEntity<>(savedEmployee,HttpStatus.CREATED);		 
	 }
	 
	 @GetMapping("{id}")
	 public ResponseEntity<EmployeeDto> getEmployeeById(@PathVariable("id") Long employeeId){
		 EmployeeDto employeeDto =employeeService.getEmployeeById(employeeId); 
		return ResponseEntity.ok(employeeDto);	 
	 }
	 
	 //build get all employees REST API
	 @GetMapping("/all")
	 public ResponseEntity<List<EmployeeDto>> getAllEmployees(){
		List<EmployeeDto> employees = employeeService.getAllEmployees();	 
		return ResponseEntity.ok(employees);
		 
	 
	 }
	 //build update employee Rest API
	 @PutMapping("{employeeId}")
	 public ResponseEntity<EmployeeDto> updateEmployee(@PathVariable("employeeId") Long employeeId, @RequestBody EmployeeDto updatedEmployee){
		EmployeeDto employeeDto = employeeService.updateEmployee(employeeId, updatedEmployee);
		return ResponseEntity.ok(employeeDto);
		 
	 }
	 
	 //build deleteById employee rest API
	 @DeleteMapping("{employeeId}")
	 public ResponseEntity<String> deleteEmplloyee(@PathVariable("employeeId") Long employeeId){
		 employeeService.deletEmployee(employeeId); 
		return ResponseEntity.ok("Employee deleted successfully");
		 
	 }
	 
	 
	 

}
