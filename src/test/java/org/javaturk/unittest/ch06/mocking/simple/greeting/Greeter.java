package org.javaturk.unittest.ch06.mocking.simple.greeting;

public interface Greeter {
	
	public String greet(String whom);
	
	public void setMessageRenderer(MessageRenderer renderer);
	
}
