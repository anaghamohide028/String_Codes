package com.stream;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class FirstNonEmpty {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
          
		
		List<String> name = Arrays.asList("", "","Anagha", "Mohide");
		
		Optional<String> nonempty =name.stream()
		.filter(s -> !s.isEmpty())
		.findFirst();
		
		System.out.println(nonempty.get());
		
	}

}
