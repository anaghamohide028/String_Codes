package com.stream;

import java.util.Arrays;
import java.util.List;

public class Anynodivisiblebythree {
	
	public static void main(String[] args) {
		
		List<Integer> num = Arrays.asList(12,3,4,5,6,7);
		
		boolean div = num.stream().anyMatch(n -> n%3==0);
		
		System.out.println(div);
	}

}
