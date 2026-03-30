package org.javaturk.unittest.ch02.lifecycle;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestExecutionExceptionHandler;

public class MyTestExecutionExceptionHandler implements TestExecutionExceptionHandler{

	@Override
	public void handleTestExecutionException(ExtensionContext ctx, Throwable ex) throws Throwable {
		printContext("handleTestExecutionException", ctx);
		System.err.println("Throwable object: " + ex.getClass().getName());
		System.err.println("Message: " + ex.getMessage());
	}
	
	private void printContext(String name, ExtensionContext ctx) {
		System.err.println("******************************************************************");
		System.err.println("in " + name + " of MyTestExecutionExceptionHandler");
		System.err.println("Test class: " + ctx.getTestClass().get().getName());
		System.err.println("Test method: " + ctx.getTestMethod());
		System.err.println("Display name: " + ctx.getDisplayName());
		System.err.println("******************************************************************");	
	}
}
