package com.stream;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class RemoveduplicatesfromList {
	
	public static void main(String[] args) {
		
		
		List<Integer> num =Arrays.asList(12,3,4,5,6,6,7,7);
		
		
		Set<Integer> set1 =new HashSet<>(num);
		System.out.println(set1);
		
		
		List<Integer> dup = num.stream()
			               .distinct()
			               .collect(Collectors.toList());
		
		System.out.println(dup);
	}

}
