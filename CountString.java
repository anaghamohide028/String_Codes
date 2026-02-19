//count how many string starts with specific letter

package com.stream;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CountString {
	
	public static void main(String[] args) {
		

	
	List<String> name = Arrays.asList("Anagha", "Suraj","Suyash","Amruta","Mona");
	
           long counted = name.stream()
			               .filter(fr -> fr.startsWith("A"))
			               .count();
			              
	
	      System.out.println(counted);
	}

}


