package com.TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.Base.BaseClass;

public class LandingPageTestCase extends BaseClass{

	@Test
	void testEmailDisplayed()
	{
		Assert.assertTrue(lp.isEmailDisplayed());
		
	}
	@Test
	void testRegisterDisplayed()
	{
		Assert.assertTrue(lp.isRegisterDisplayed());
	}
	@Test
	void testAdvanceSearchDisplayed()
	{
		Assert.assertTrue(lp.isAdvanceSearchDisplayed());
	}
	
	@Test
	void testEmailClickable()
	{
		lp.isEmailClickable();
		Assert.assertEquals(driver.getCurrentUrl(),"https://javabykiran.in/other/CC/login");
	}
	@Test
	void testRegisterClickable()
	{
		lp.isRegisterClickable();
		Assert.assertEquals(driver.getCurrentUrl(),"https://javabykiran.in/other/CC/register");
	}
	@Test
	void testAdvanceSearchClickable()
	{
		lp.isAdvanceSearchClickable();
		Assert.assertEquals(driver.getCurrentUrl(),"https://javabykiran.in/other/CC/search");
	}
	@Test
	public void testInSeachbox()
	{
		lp.searchBox("dgqwudgq");
		Assert.assertEquals(lp.NoProduct(), "No products found.");
	}
	
	
}
