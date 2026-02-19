package com.stream;

import java.util.Arrays;
import java.util.List;

public class greaterthan {

	
	public static void main(String[] args) {
		
		List<Integer> number= Arrays.asList(3,7,12,5,11,20);
		
		 int  Greaternum =number.stream()
				          .filter(n -> n>10)
				          .sorted()
				          .findFirst()
				           .get();
		 
		 System.out.println(Greaternum);
	}
}
