//find average age in a list of persons

package com.stream;

import java.util.Arrays;
import java.util.List;

public class AvgAgeInListofPeople {
	
	public static void main(String[] args) {
		
		
		List<Person> pr = Arrays.asList(
				
				new Person("anagha",26),
				new Person("amruta",27),
				new Person("suraj",30),
				new Person("suyash",20));
		
		      double avgage =pr.stream()
		      .mapToInt(Person::getAge)
		      .average()
		      .orElse(0.0);
		      
		      System.out.println(avgage);
		
		
		
	}

}
