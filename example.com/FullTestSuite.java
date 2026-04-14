package com.example;

import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;
import org.junit.platform.suite.api.SuiteDisplayName;

@Suite
@SuiteDisplayName("My Project Test Suite")
@SelectPackages("com.example") // Ye package ke saare tests ko ek saath chalayega
public class FullTestSuite {
    // Iske andar kuch nahi likhna, sirf annotations kaam karengi
}