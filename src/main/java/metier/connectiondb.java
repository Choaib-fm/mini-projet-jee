package metier;

import java.sql.Connection;
import java.sql.DriverManager;

public class connectiondb {

	public connectiondb() {}
		 private static Connection conn=null;
			
		 
		 static {
			 try {
				 Class.forName("com.mysql.cj.jdbc.Driver");
				 conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/location_voiture","root","");
			 }
			 catch(Exception e){
				 e.printStackTrace();
			 }
		 }


		 public static Connection getConn() {
			 return conn;
		 }
	}


