package com.SpringBootCrud.service;

import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.SpringBootCrud.Dto.EmpDto;
import com.SpringBootCrud.Entity.Employee;
import com.SpringBootCrud.Repository.EmpRepo;

@Service
public class EmpServiceimpl implements EmpService {

	 @Autowired
	 private EmpRepo empRepo;
	 
	 @Autowired
	 private ModelMapper modelMapper;

	private Optional<Employee> byId;
	 
	@Override
	public EmpDto createEmployee(EmpDto empDto) {
		
		    Employee employee = this.dtotoemployee(empDto);
		         Employee save = this.empRepo.save(employee);
		          
		return this.empTodto(save);
	}

	@Override
	public EmpDto updateEmployee(EmpDto empDto, Integer id) {
		
 Employee employee = this.empRepo.findById(id).orElseThrow(()-> new RuntimeException("Resource Not Found"));
		
                  employee.setName(empDto.getName());
                  employee.setCity(empDto.getCity());
                  employee.setSalary(empDto.getSalary());
                  
                  Employee save = this.empRepo.save(employee);
                  EmpDto empTodto = this.empTodto(employee);
                  
		return empTodto;
	}

	@Override
	public void deleteEmployee( Integer id) {
		
		  Employee employee = this.empRepo.findById(id).orElseThrow(()-> new RuntimeException("Resource not found"));
		 
		     this.empRepo.delete(employee);
		
		     
		
		
		
	}

	@Override
	public EmpDto getEmployee(Integer id) {
		
		  Employee employee = this.empRepo.findById(id).orElseThrow(()-> new RuntimeException("Resource not found"));
	
	         EmpDto empDto = this.empTodto(employee);
	         
	         return empDto;
	}
	
	public Employee dtotoemployee(EmpDto empDto) {
		
		   Employee employee = this.modelMapper.map(empDto, Employee.class);
		   
		   return employee;	   
	}
	
	 public EmpDto empTodto(Employee employee) {
		 
		   EmpDto empDto = this.modelMapper.map(employee, EmpDto.class);
		   
		   return empDto;
	 }

	
	
}