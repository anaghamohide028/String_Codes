package com.stream;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;

public class Flattenthelist {
	
	
	public static void main(String[] args) {
		
		
		List<List<Integer>> num = Arrays.asList(
				
				Arrays.asList(2,3,4),
				Arrays.asList(1,2,6),
				Arrays.asList(3,8,9)
				);
		
		 List<Integer> flat = num.stream()
			                  .flatMap(List::stream)
			                  .toList();
		 
		 System.out.println(flat);
	}

}
