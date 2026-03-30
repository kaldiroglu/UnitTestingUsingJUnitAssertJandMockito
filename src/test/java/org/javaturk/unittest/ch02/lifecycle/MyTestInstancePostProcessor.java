package org.javaturk.unittest.ch02.lifecycle;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestInstancePostProcessor;

import java.util.Date;

public class MyTestInstancePostProcessor implements TestInstancePostProcessor {

	@Override
	public void postProcessTestInstance(Object instance, ExtensionContext ctx) throws Exception {
		Date date = new Date();
		instance.getClass().getMethod("setDate", Date.class).invoke(instance, date);
	}

	private void printContext(String name, ExtensionContext ctx) {
		System.err.println("******************************************************************");
		System.err.println("in " + name + " of MyTestInstancePostProcessor");
		System.err.println("Test class: " + ctx.getTestClass().get().getName());
		System.err.println("Test method: " + ctx.getTestMethod());
		System.err.println("Display name: " + ctx.getDisplayName());
		System.err.println("******************************************************************");
	}

}
