package com.stream;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Employeebydeptgreaterthantwo {
	
	public static void main(String[] args) {
		
		

		List<Employee> employee =Arrays.asList(
				  
				new Employee(1,"Anagha",50000,"IT"),
				new Employee(2,"amruta",60000,"HR"),
				new Employee(3,"suraj",30000,"dev"),
				new Employee(4,"suyash",20000,"IT"),
		        new Employee(4,"Mona",80000,"HR"),
		        new Employee(4,"sona",90000,"HR"));
		
		List<String> list =employee.stream()
		        .collect(Collectors.groupingBy(Employee::getDept,Collectors.counting()))
		        .entrySet()
		        .stream()
		        .filter(e -> e.getValue()> 2)
		        .map(Map.Entry::getKey)
		        .toList();
		
		System.out.println(list);
		
	}

}
