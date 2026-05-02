package com.dolibarr.erp.generic.webdriverutility;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;

public class JavaUtility {
     public int getRandomNum(int num) {
    	     Random rand = new Random();
    	     int random = rand.nextInt(num);
    	     return random;
     }
     public String getDateMMDDYYYY() {
    	     SimpleDateFormat sdf = new SimpleDateFormat("MM-dd-yyyy");
    	     String date = sdf.format(new Date());
    	     return date;  
     }
}
