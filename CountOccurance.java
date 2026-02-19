package com.stream;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CountOccurance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<String> fruit = Arrays.asList("Banana","Apple","Apple","Banana","Banana","orange");
		
		
		Map<String,Long> output=fruit.stream()
		       .collect(Collectors.groupingBy(Function.identity() ,Collectors.counting()));
		
		System.out.println(output);

	}

}
