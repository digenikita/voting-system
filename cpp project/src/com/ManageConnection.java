package com;
import java.sql.DriverManager;


public class ManageConnection {
	public static java.sql.Connection getConnection() {
		java.sql.Connection con = null;
		try {
			Class.forName ( "com.mysql.jdbc.Driver" ) ;  
	         con = DriverManager.getConnection ( "jdbc:mysql://localhost:3306/onlinevoting" , "root" , "nikitadige03" ) ;
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		 return con;
	}
	public static void main(String[] args) {
		
	}

}
