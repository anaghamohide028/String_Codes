package com.stream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class HighestSalaryinDept {
	
	public static void main(String[] args) {
		
		
		List<Employee> employee =Arrays.asList(
				  
				new Employee(1,"Anagha",50000,"IT"),
				new Employee(2,"amruta",60000,"HR"),
				new Employee(3,"suraj",30000,"dev"),
				new Employee(4,"suyash",20000,"IT"),
		        new Employee(4,"Mona",80000,"HR"));
		
		
		         Map<String,Optional<Employee>>output=employee.stream()
		         .collect(Collectors.groupingBy(Employee::getDept,
		        		 Collectors.maxBy(Comparator.comparing(Employee::getSalary))));
		         
		         System.out.println(output);
		
		
	}

}
