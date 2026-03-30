package org.javaturk.unittest.ch06.mocking.simple.greeting;

public interface MessageRenderer {

	public void render();

	public void setMessageProvider(MessageProvider provider);
}
