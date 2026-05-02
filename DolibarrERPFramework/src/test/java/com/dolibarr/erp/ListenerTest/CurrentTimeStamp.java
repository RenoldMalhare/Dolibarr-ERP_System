package com.dolibarr.erp.ListenerTest;

import java.util.Date;

public class CurrentTimeStamp {
    public static void main(String[] args) {
		String timeStamp = new Date().toString().replace(" ", "_").replace(":", "_");
		
		System.out.println(timeStamp);
	}
}
