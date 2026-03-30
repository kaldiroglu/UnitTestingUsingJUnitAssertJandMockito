package org.javaturk.unittest.ch06.domain.greet;

public class Greeter {
	
	public String greet(String whom){
//		return null;
		if(whom == null | whom == "")
			throw new IllegalArgumentException("Problem with whom.");
		return "Hello " + whom + " :)";
	}
}
