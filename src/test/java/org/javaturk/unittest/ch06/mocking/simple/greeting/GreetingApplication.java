package org.javaturk.unittest.ch06.mocking.simple.greeting;

public class GreetingApplication {

	public static void main(String[] args) {
		GreetingApplication app = new GreetingApplication();
		Greeter greeter = new Selam();
		MessageRenderer renderer = new ErrorOutputMessageRenderer();
		System.out.println(app.doGreet(greeter, renderer, "Murat"));
	}

	public String doGreet(Greeter greeter, MessageRenderer renderer, String name) {
		String greeting = null;
		if (greeter != null & renderer != null) {
			greeter.setMessageRenderer(renderer);
			greeting  = greeter.greet(name);
		}
		return greeting;
	}
}
