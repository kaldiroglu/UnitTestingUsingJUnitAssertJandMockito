package org.javaturk.unittest.ch06.mocking.simple.greeting;

public class Selam extends AbstractGreeter{

	@Override
	public String greet(String whom) {
		return "Selam " + whom + " :)";
	}
}
