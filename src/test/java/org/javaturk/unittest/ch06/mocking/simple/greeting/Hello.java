package org.javaturk.unittest.ch06.mocking.simple.greeting;

public class Hello extends AbstractGreeter{

	@Override
	public String greet(String whom) {
		return "Hello " + whom;
	}
}
