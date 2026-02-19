package com.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public class AverageofallElements {
	
	public static void main(String[] args) {
		
		List<Integer> number =Arrays.asList(1,2,5,6,7,8);
		
		double avg = number.stream()
				  .mapToInt(Integer::intValue)
				  .average()
				  .orElse(0.0);
		
		System.out.println(avg);
		
				  
				
	}

}
