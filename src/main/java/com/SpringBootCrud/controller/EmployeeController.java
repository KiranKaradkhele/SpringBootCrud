package com.SpringBootCrud.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.SpringBootCrud.Dto.EmpDto;
import com.SpringBootCrud.Entity.Employee;
import com.SpringBootCrud.service.EmpServiceimpl;

@RestController
public class EmployeeController {
	
	@Autowired
	  private EmpServiceimpl empServiceimpl;
	
	
	
	@PostMapping("/create/emp")
	public ResponseEntity<EmpDto> createEmployee(@RequestBody EmpDto empDto){
		
		  EmpDto employee = this.empServiceimpl.createEmployee(empDto);
		  
		   return new ResponseEntity<EmpDto>(employee, HttpStatus.OK);
		 
		
	}
	
	@GetMapping("/emp/{empid}")
	
	  public ResponseEntity<EmpDto> getEmpById(@PathVariable Integer id){
		
		    EmpDto employee = this.empServiceimpl.getEmployee(id);
		    
		    return new ResponseEntity<EmpDto>(employee, HttpStatus.OK);
	}
	
	 @PutMapping("update/emp/{id}")
	  
	   public ResponseEntity<EmpDto> updateEmployee(@RequestBody EmpDto empDto,@PathVariable Integer id){
		  
		     EmpDto updateEmployee = this.empServiceimpl.updateEmployee(empDto, id);
		     
		     return new ResponseEntity<EmpDto>(updateEmployee, HttpStatus.OK);  
		  
	  }
	  
	 @DeleteMapping("/emp/{id}")
	  
	   public ResponseEntity<String> deleteEmployee(@PathVariable Integer id){
		  
		    this.empServiceimpl.deleteEmployee(id);
		  
		   return ResponseEntity.ok("Employee deleted successfully");
	  }

}
