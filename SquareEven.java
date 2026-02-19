package com.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SquareEven {
	
	public static void main(String[] args) {
		
		List<Integer> number = Arrays.asList(12,34,45,23,21);
		
		List<Integer> squareeven = number.stream()
				                   .filter(n-> n%2==0)
				                   .map(n1 -> n1*n1)
				                   .collect(Collectors.toList());
		
		System.out.println(squareeven);
	}

}
