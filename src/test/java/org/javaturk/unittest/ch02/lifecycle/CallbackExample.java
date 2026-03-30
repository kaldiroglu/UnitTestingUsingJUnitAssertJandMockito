package org.javaturk.unittest.ch02.lifecycle;

import org.junit.jupiter.api.extension.*;

public class CallbackExample implements BeforeAllCallback, AfterAllCallback, BeforeEachCallback, AfterEachCallback, BeforeTestExecutionCallback, AfterTestExecutionCallback {

	@Override
	public void afterEach(ExtensionContext ctx) throws Exception {
		printContext("afterEach", ctx);	
	}

	@Override
	public void beforeEach(ExtensionContext ctx) throws Exception {
		printContext("beforeEach", ctx);	
	}

	@Override
	public void afterAll(ExtensionContext ctx) throws Exception {
		printContext("afterAll", ctx);		
	}

	@Override
	public void beforeAll(ExtensionContext ctx) throws Exception {
		printContext("beforeAll", ctx);			
	}

	@Override
	public void beforeTestExecution(ExtensionContext ctx) throws Exception {
		printContext("beforeTestExecution", ctx);			
	}
	
	@Override
	public void afterTestExecution(ExtensionContext ctx) throws Exception {
		printContext("afterTestExecution", ctx);		
	}
	
	private void printContext(String name, ExtensionContext ctx) {
		System.err.println("******************************************************************");
		System.err.println("in " + name + " of CallbackExample");
		System.err.println("Test class: " + ctx.getTestClass().get().getName());
		System.err.println("Test method: " + ctx.getTestMethod());
		System.err.println("Display name: " + ctx.getDisplayName());
		System.err.println("******************************************************************");	
	}
}
