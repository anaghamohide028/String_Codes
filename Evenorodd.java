package com.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Evenorodd {
	
	public static void main(String[] args) {
		
		
		List<Integer> numbers = Arrays.asList(12,34,56,78,87);
		
		List<Integer> result =numbers.stream()
		                      .filter(n -> n%2==0)
		                      .toList();
		
		System.out.println(result);
		
		
	}

}
