package org.javaturk.unittest.ch06.mocking.simple.greeting;

public class HelloWorldMessageProvider implements MessageProvider {

	@Override
	public String getMessage() {
		return "Hello World!";
	}

}
