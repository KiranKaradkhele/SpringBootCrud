package com.SpringBootCrud.service;

import com.SpringBootCrud.Dto.EmpDto;

public interface EmpService {
	
	   EmpDto createEmployee(EmpDto empDto);
	   EmpDto updateEmployee(EmpDto empDto, Integer id);
	   void deleteEmployee(Integer id);
	   EmpDto getEmployee(Integer id);
	   

}
