package com.dolibarr.erp.ListenerTest;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.dolibarr.erp.genericBaseConfig.BaseClass;
//@Listeners(com.dolibarr.erp.generic.listenerUtility.ListenerImplementationClass.class)
public class ListenerTest extends BaseClass {
	@Test
	public void createContactTest() {
		System.out.println("executeCreateContactTest");
        System.out.println("Step-1");
        Assert.assertEquals("home", "Home");
        System.out.println("Step-2");
        System.out.println("Step-3");
        System.out.println("Step-4");
	}
	
	@Test
	public void createContactWithAddressTest() {
		System.out.println("executeCreateContactWithAddressTest");
        System.out.println("Step-1");
        Assert.assertEquals("home", "home");
        System.out.println("Step-2");
        System.out.println("Step-3");
        System.out.println("Step-4");
	}
}
