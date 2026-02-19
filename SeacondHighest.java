package com.stream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class SeacondHighest {
	
	public static void main(String[] args) {
		
		List<Integer> ls = Arrays.asList(12,34,56,67,89);
	              int  seacondHighest = ls.stream()
				                        .sorted(Comparator.reverseOrder())
				                        //.skip(1)//skip 1
				                        .skip(2)//skip first two
				                        .findFirst()
		                                 .get();
				              
			System.out.println(seacondHighest);
	
	}

}
