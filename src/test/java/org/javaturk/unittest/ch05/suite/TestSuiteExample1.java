package org.javaturk.unittest.ch05.suite;


import org.javaturk.unittest.ch02.lifecycle.TestLifecycle1;
import org.javaturk.unittest.ch02.lifecycle.TestLifecycle2;
import org.junit.platform.suite.api.Select;
import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;
import org.junit.platform.suite.api.SuiteDisplayName;

@Suite
@SuiteDisplayName("SuiteLifecycle2")
@Select("package:org.javaturk.unittest.ch05.tag")
@Select({"^.*Lifecycle[0-2]+", "^[D]?.*Class"})
@SelectClasses({TestLifecycle1.class, TestLifecycle2.class})
//@IncludeClassNamePatterns({"^.*Lifecycle[0-2]+", "^[D]?.*Class"})
//@ExcludeClassNamePatterns("^.*2")
public class TestSuiteExample1 {

}
