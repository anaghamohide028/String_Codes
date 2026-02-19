package com.stream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SortEmployeeBySalary {
	
	public static void main(String[] args) {
		
		List<Employee> employee =Arrays.asList(
				  
				new Employee(1,"Anagha",50000,"IT"),
				new Employee(2,"amruta",60000,"HR"),
				new Employee(3,"suraj",30000,"dev"),
				new Employee(4,"suyash",20000,"IT"));
		
		
		          List<Employee> sortedlist= employee.stream()
		           .sorted(Comparator.comparing(Employee::getSalary))
		           .toList();
		          
		          System.out.println(sortedlist);
	}

}
