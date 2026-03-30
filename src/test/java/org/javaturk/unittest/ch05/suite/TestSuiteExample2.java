package org.javaturk.unittest.ch05.suite;

import org.javaturk.unittest.ch05.tag.TaggingTest;
import org.junit.platform.runner.JUnitPlatform;
import org.junit.platform.suite.api.ExcludeClassNamePatterns;
import org.junit.platform.suite.api.ExcludePackages;
import org.junit.platform.suite.api.ExcludeTags;
import org.junit.platform.suite.api.IncludeTags;
import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.SuiteDisplayName;
import org.junit.runner.RunWith;

@RunWith(JUnitPlatform.class)
@SuiteDisplayName("SuiteLifecycle2")
@SelectPackages("org.javaturk.unittest.ch05.tag")
@SelectClasses({TaggingTest.class})
@IncludeTags({"Production", "tax"})
//@ExcludeTags({"import"})
public class TestSuiteExample2 {

}
