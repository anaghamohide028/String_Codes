package com.stream;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Groubydeptandcalavg {
	
	public static void main(String[] args) {
		
		
		List<Employee> employee =Arrays.asList(
				  
				new Employee(1,"Anagha",50000,"IT"),
				new Employee(2,"amruta",60000,"HR"),
				new Employee(3,"suraj",30000,"dev"),
				new Employee(4,"suyash",20000,"IT"));
		
		
		Map<String,Double> output=employee.stream()
                 .collect(Collectors.groupingBy(Employee::getDept,Collectors.averagingDouble(Employee::getSalary)));
		
		    System.out.println(output);
	}

}
