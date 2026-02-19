package com.stream;

import java.util.Arrays;
import java.util.List;

public class positivenumber {
	
	public static void main(String[] args) {
		
		
		List<Integer> num = Arrays.asList(12,3,4,5,6,7);
		
		
		boolean positive = num.stream().allMatch(n-> n>0);
		
		System.out.println(positive);
				
	}

}
