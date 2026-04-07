package com.javaguides.ems.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.javaguides.ems.dto.EmployeeDto;
import com.javaguides.ems.entity.Employee;
import com.javaguides.ems.exception.ResourseNotFoundException;
import com.javaguides.ems.mapper.EmployeeMapper;
import com.javaguides.ems.repository.EmployeeRepository;
import com.javaguides.ems.service.EmployeeService;
@Service
public class EmployeeServiceImpl implements EmployeeService {
	
	@Autowired
	private EmployeeRepository employeeRepository;

	@Override
	public EmployeeDto createEmployee(EmployeeDto employeeDto) {
		Employee employee= EmployeeMapper.mapToEmployee(employeeDto);
		Employee savedEmployee= employeeRepository.save(employee);
		return EmployeeMapper.mapToEmployeeDto(savedEmployee);	
	}

	@Override
	public EmployeeDto getEmployeeById(Long employeeId) {
		Employee employee=employeeRepository.findById(employeeId)
				.orElseThrow(()->new ResourseNotFoundException("Employee is not exists with given Id "+employeeId));
		return EmployeeMapper.mapToEmployeeDto(employee);
	}

	@Override
	public List<EmployeeDto> getAllEmployees() {
		 List<Employee> employees=employeeRepository.findAll();
		return employees.stream().map((employee)->EmployeeMapper.mapToEmployeeDto(employee)).collect(Collectors.toList()) ;
	}

	@Override
	public EmployeeDto updateEmployee(Long employeeId, EmployeeDto updatedEmployee) {
		Employee employee=employeeRepository.findById(employeeId)
		.orElseThrow(()-> new ResourseNotFoundException("employee not exists with given id"));
		employee.setFirstName(updatedEmployee.getFirstName());
		employee.setLastName(updatedEmployee.getLastName());
		employee.setEmail(updatedEmployee.getEmail());
		Employee updatedEmployeeObj=employeeRepository.save(employee);	
		return EmployeeMapper.mapToEmployeeDto(updatedEmployeeObj) ;
	}

	@Override
	public void deletEmployee(Long employeeId) {
		Employee employee=employeeRepository.findById(employeeId)
				.orElseThrow(()-> new ResourseNotFoundException("employee not exists with given id"));
		employeeRepository.deleteById(employeeId);
		
		
	}

}
