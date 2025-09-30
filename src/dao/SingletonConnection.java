package dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class SingletonConnection {
	
	static java.sql.Statement transmission;
	private static Connection c; 

	 private static Connection setC() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			 System.out.println ("Driver ok");
            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/Bib", "root", "");
            System.out.println ("Connexion ok");
            
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return c; 
	}
	
	public static Connection getC() {
		if (c != null)
			return c;
		else {
			return setC();
		}
	}}
