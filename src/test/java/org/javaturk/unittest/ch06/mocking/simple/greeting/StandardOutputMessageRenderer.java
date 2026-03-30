package org.javaturk.unittest.ch06.mocking.simple.greeting;

public class StandardOutputMessageRenderer implements MessageRenderer {

	private MessageProvider messageProvider = null;

	@Override
	public void setMessageProvider(MessageProvider provider) {
		this.messageProvider = provider;
	}

	public void render() {
		System.out.println(messageProvider.getMessage());
	}
}
