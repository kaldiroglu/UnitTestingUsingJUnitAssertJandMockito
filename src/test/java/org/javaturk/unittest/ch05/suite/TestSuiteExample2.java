package org.javaturk.unittest.ch05.suite;

import org.junit.platform.suite.api.*;

@Suite
@SuiteDisplayName("SuiteLifecycle2")
@Select("package:org.javaturk.unittest.ch05.tag")
@Select("class:org.javaturk.unittest.ch05.tag.TaggingTest")
//@IncludeTags("Production & tax")
//@ExcludeTags({"import"})
public class TestSuiteExample2 {

}
