package com.SpringBootCrud.Dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class EmpDto {
	
	  private Integer id;
	  private String name;
	  private String city;
	  private long salary;

}
