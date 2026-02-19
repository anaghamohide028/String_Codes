package com.stream;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupWordsbyLength {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<String> fruit = Arrays.asList("Banana","Apple","ball","bat","cat");
		
		
		Map<Integer,List<String>> output =fruit.stream()
		      .collect(Collectors.groupingBy(String::length));
		
		
		System.out.println(output);
		
		

	}

}
