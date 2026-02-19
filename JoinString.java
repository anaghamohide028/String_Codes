//join string in a list in a single comma separated list

package com.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class JoinString {
	
	public static void main(String[] args) {
		
		
		List<String> name = Arrays.asList("Anagha", "Suraj","Suyash","Amruta","Mona");
		
		String join =name.stream()
				           .collect(Collectors.joining(",","[","]"));
		
		System.out.println(join);
				           
	}

}
