package org.javaturk.unittest.ch05.suite;

import org.javaturk.unittest.ch02.lifecycle.TestLifecycle1;
import org.javaturk.unittest.ch02.lifecycle.TestLifecycle2;
import org.junit.platform.runner.JUnitPlatform;
import org.junit.platform.suite.api.ExcludeClassNamePatterns;
import org.junit.platform.suite.api.IncludeClassNamePatterns;
import org.junit.platform.suite.api.IncludeTags;
import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.SuiteDisplayName;
import org.junit.runner.RunWith;

@RunWith(JUnitPlatform.class)
@SuiteDisplayName("SuiteLifecycle1")
@SelectPackages("org.javaturk.unittest.ch02.lifecycle")
//@SelectClasses({TestLifecycle1.class, TestLifecycle2.class})
@IncludeClassNamePatterns({"^.*Lifecycle[0-2]+", "^[D]?.*Class"})
@ExcludeClassNamePatterns("^.*2")
public class TestSuiteExample1 {

}
