package com.utilities;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class MyListener implements ITestListener{

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("Test Case Excution Started "+result.getName());
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("Test Case Pass "+result.getName());
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("Test Case fail "+result.getName());
		try {
			ScreenShots.getInstance(result.getName());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("Test Case skip "+result.getName());
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("Test suite execution started ");
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("Test suite execution completed ");
	}

}
