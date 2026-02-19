package com.stream;

import java.util.Arrays;
import java.util.List;

public class MaxNumberInList {
	
	
	public static void main(String[] args) {
		
		List<Integer> num =Arrays.asList(12,34,5,6,78,9);
		
		int max = num.stream().reduce(Integer::max).get();
		
		System.out.println(max);
		
		
	}

}
