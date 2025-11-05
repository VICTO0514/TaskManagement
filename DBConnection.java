package app;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection{
	
	private static Connection con = null;
	
	private DBConnection() {}
	
	public static Connection getConnection() throws ClassNotFoundException {
		if(con == null) {
			try(InputStream input = DBConnection.class.getClassLoader().getResourceAsStream("db.properties")){
				if(input == null) {
					throw new FileNotFoundException("db.properties not found in classpath");
				}
				
				Properties p = new Properties();
				p.load(input);
				
				String url = p.getProperty("url");
				String user = p.getProperty("user");
				String password = p.getProperty("password");
				String driver = p.getProperty("driver");
				
				Class.forName(driver);
				
				con = DriverManager.getConnection(url,user,password);
				con.setAutoCommit(true);
				
				System.out.println("Connected to database successfully!");
			}
			catch(IOException | SQLException e) {
				System.out.println("Error while Connection to DB " + e.getMessage());
				e.printStackTrace();
			}
		}
		
		return con;
	}
	
}