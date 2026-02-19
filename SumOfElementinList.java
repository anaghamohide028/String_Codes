package com.stream;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class SumOfElementinList {
	
	public static void main(String[] args) {
		
		
		List<Integer> number =Arrays.asList(12,23,34,5,6,78);
		
		Optional<Integer> sum = number.stream()
			         .reduce((a,b) -> a+b);
		
		System.out.println(sum);
	}

}
