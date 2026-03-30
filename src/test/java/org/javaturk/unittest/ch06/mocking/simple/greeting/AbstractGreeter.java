package org.javaturk.unittest.ch06.mocking.simple.greeting;

public abstract class AbstractGreeter implements Greeter{
	
	private MessageRenderer renderer;
	
	public void setMessageRenderer(MessageRenderer renderer) {
		this.renderer = renderer;
	}

}
