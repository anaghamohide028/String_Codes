package com.stream;

import java.util.Arrays;
import java.util.List;

public class sumofeven {
	
	public static void main(String[] args) {
		
		List<Integer> number = Arrays.asList(12,3,4,56,78,9);
		
		int sum = number.stream()
				.filter(n-> n%2==0)
				.reduce(0, (a,b)-> a+b);
		
		System.out.println(sum);
	}

}
