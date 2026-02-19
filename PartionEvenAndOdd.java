package com.stream;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PartionEvenAndOdd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Integer> ls = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
		
		   Map<Boolean,List<Integer>> output= ls.stream()
		   .collect(Collectors.partitioningBy(n -> n%2==0));
		   
		   
		   System.out.println("Even Numbers:"+output.get(true));
		   System.out.println("odd Numbers:"+output.get(false));
		    
		    
		    

	}

}
