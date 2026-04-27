package com.qa.restfullbooker.utils;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

public class Listener implements ITestListener {
    private ExtentReports extent = ExtendReportManager.getInstance();
    private ExtentTest test;

    @Override
    public void onTestStart(ITestResult result) {
        // Test shuru hote hi report mein entry banegi
        test = extent.createTest(result.getMethod().getMethodName());
    }

    @Override
    public void onFinish(ITestContext context) {
        // Sabse zaroori line! Iske bagair folder/file nahi banti
        extent.flush(); 
    }
}