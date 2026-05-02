package com.dolibarr.erp.ListenerTest;

import org.testng.Assert;
import org.testng.annotations.Test;

public class RetryAnalyzerTestprogram {
	@Test(retryAnalyzer = com.dolibarr.erp.generic.listenerUtility.RetryAnalyzer.class)
	public void createContactTest() {
		System.out.println("executeCreateContactTest");
        System.out.println("Step-1");
        Assert.assertEquals("home", "Home");
        System.out.println("Step-2");
        System.out.println("Step-3");
        System.out.println("Step-4");
	}
}
