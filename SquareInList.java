package com.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SquareInList {
	
	public static void main(String[] args) {
		
		
		List<Integer> numbers = Arrays.asList(12,34,2,5,6);
		
		List<Integer> squares = numbers.stream()
				                .map(n -> n*n)
				                .collect(Collectors.toList());
		
      System.out.println(squares);
		
		
	}

}
