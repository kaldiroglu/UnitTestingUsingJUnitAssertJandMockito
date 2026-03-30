package org.javaturk.unittest.ch06.mocking.simple.greeting;

public class ErrorOutputMessageRenderer implements MessageRenderer {
	
	// MessageProvider is Java Interface
		private MessageProvider messageProvider = null;

	@Override
	public void render() {
		System.err.println(messageProvider.getMessage());
	}

	@Override
	public void setMessageProvider(MessageProvider provider) {
		this.messageProvider = provider;
	}

}
