package com.dolibarr.erp.generic.databaseutility;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import oracle.jdbc.OracleDriver;

public class DatabaseUtility {
	Connection con;
    public void getDbconnection(String url, String username, String password) {
    	    try {    
       	  Driver driver = new OracleDriver();
    	     
    	      DriverManager.registerDriver(driver);
    	     
    	   
		  con = DriverManager.getConnection(url,username, password);
		} catch (SQLException e) {}    
    }
    
    public void closeDbconnection() {
    	try {
		con.close();
	} catch (Exception e) {}
    	
    }
    
    public ResultSet executeSelectQuery(String query) {
		ResultSet result = null;
		Statement stat;
		try {
			stat = con.createStatement();
			result= stat.executeQuery(query);
		} catch (Exception e) {}
		
		return result;
	}
    
    public int executeNonSelectQuery(String query) {
    	    int result = 0; 
    	    try {
    	    	   Statement stat = con.createStatement();
    	    	   result = stat.executeUpdate(query);
    	    }catch (Exception e) {
			}
        return result;  
    }
}

