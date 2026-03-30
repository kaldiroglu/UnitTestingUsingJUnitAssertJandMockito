//package org.javaturk.unittest.ch05;
//
//import org.junit.platform.launcher.Launcher;
//import org.junit.platform.launcher.LauncherDiscoveryRequest;
//import org.junit.platform.launcher.TestPlan;
//import org.junit.platform.launcher.core.LauncherDiscoveryRequestBuilder;
//import org.junit.platform.launcher.core.LauncherFactory;
//import org.junit.platform.launcher.listeners.SummaryGeneratingListener;
//import org.junit.platform.launcher.listeners.TestExecutionSummary;
//
//import static org.junit.platform.engine.discovery.DiscoverySelectors.*;
//
//public class LauncherDiscoveryRequestBuilderExample {
//
//	public static void main(String[] args) {
//		LauncherDiscoveryRequest request = LauncherDiscoveryRequestBuilder.request()
//	     .selectors(
//	        selectPackage("org.javaturk.unittest.ch03.assertion.equality"),
//	        selectClass("org.javaturk.unittest.ch03.equality.AssertEqualsExample")
////	        selectMethod("org.javaturk.unittest.ch03.equality.AssertEqualsExample#testAssertEqualsWithPrimitiveInts")
//	     )
//	     .build();
//
//		Launcher launcher = LauncherFactory.create();
////		TestPlan testPlan = launcher.discover(request);
//
//		SummaryGeneratingListener listener = new SummaryGeneratingListener();
//		launcher.registerTestExecutionListeners(listener);
//		launcher.execute(request);
//		TestExecutionSummary summary = listener.getSummary();
//		ConsoleLauncherExample.processTestExecutionSummary(summary);
//	}
//}
