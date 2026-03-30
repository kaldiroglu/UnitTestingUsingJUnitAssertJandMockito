package org.javaturk.unittest.ch06.mocking.simple.greeting;

public class SelamMessageProvider implements MessageProvider{

	@Override
	public String getMessage() {
		return "Selam :)";
	}
}
