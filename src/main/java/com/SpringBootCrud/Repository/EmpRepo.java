package com.SpringBootCrud.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.SpringBootCrud.Entity.Employee;

public interface EmpRepo extends JpaRepository<Employee, Integer>{

}
