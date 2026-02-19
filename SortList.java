package com.stream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;

public class SortList {
	
	public static void main(String[] args) {
		
		List<Integer> number =Arrays.asList(1,2,5,6,7,8);
		
		List<Integer> sort = new LinkedList<>(number);
		
		System.out.println(sort);
		
		
		List<Integer> sort1 = number.stream()
				              .sorted()
				              .toList();
		
		System.out.println(sort1);
		
		
		List<Integer> sort2= number.stream()
	              .sorted(Comparator.reverseOrder())
	              .toList();

System.out.println(sort2);
	}

}
