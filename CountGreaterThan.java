//count greater than 5

package com.stream;
import java.util.Arrays;
import java.util.List;

public class CountGreaterThan {
	
	public static void main(String[] args) {
		
		
		List<Integer> number =Arrays.asList(1,2,5,6,7,8);
		
		long num = number.stream()
				            .filter(n-> n>5)
				            .count();
				            
		
		System.out.println(num);
		
		
		
		
		
	}

}
