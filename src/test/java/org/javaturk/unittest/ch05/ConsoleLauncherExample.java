//package org.javaturk.unittest.ch05;
//
//import java.util.List;
//import java.util.Optional;
//
////import org.junit.platform.console.ConsoleLauncher;
////import org.junit.platform.console.ConsoleLauncherExecutionResult;
////import org.junit.platform.launcher.listeners.TestExecutionSummary;
////import org.junit.platform.launcher.listeners.TestExecutionSummary.Failure;
//
//public class ConsoleLauncherExample {
//
//	public static void main(String[] args) {
////		String[] arg = { "-c org.javaturk.unittest.ch02.lifecycle.TestLifecycle1" };
//		String[] arg = { "-p org.javaturk.unittest" };
//		ConsoleLauncherExecutionResult result = ConsoleLauncher.execute(System.out, System.err, arg);
//		System.out.println("****************************************");
//		Optional<TestExecutionSummary> optSummary = result.getTestExecutionSummary();
//		if (optSummary.isPresent()) {
//			TestExecutionSummary summary = optSummary.get();
//			processTestExecutionSummary(summary);
//		}
//		System.out.println("****************************************");
//	}
//
//	public static void processTestExecutionSummary(TestExecutionSummary summary) {
//		List<Failure> failures = summary.getFailures();
//		int numberOfFailures = failures.size();
//		if (numberOfFailures > 0) {
//			System.out.println("There are " + numberOfFailures + " failures:");
//			for (Failure failure : failures) {
//				System.out.println(failure.getTestIdentifier());
//			}
//		} else {
//			System.out.println("There are no failures");
//			long testFoundCount = summary.getTestsFoundCount();
//			System.out.println("Test count: " + testFoundCount);
//
//			long testSucceededCount = summary.getTestsSucceededCount();
//			System.out.println("Successfull test count: " + testSucceededCount);
//		}
//	}
//}
