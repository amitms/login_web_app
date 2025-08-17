package com.login.repository;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

import com.login.ClientApplication;
import com.login.entity.Customer;
import com.login.repository.CustomerDAO;

public class CustomerDAOImpl implements CustomerDAO {
	final Logger LOGGER = Logger.getLogger(ClientApplication.class.getName());
	
	Connection con = null;
	PreparedStatement stmt = null;
	ResultSet rs = null;
	
	@Override
	public void insert(Customer customer) {
		try (FileInputStream fis = new FileInputStream("src/main/resources/application.properties");){
			
			LOGGER.setLevel(Level.ALL);
			Properties p = new Properties();
			p.load(fis);
			String dname =(String) p.getProperty("JDBC_DRIVER");
			String url = (String) p.getProperty("JDBC_URL");
			String username = (String) p.get("USER");
			String password = (String) p.get("PASSWORD");
			
			Class.forName(dname);
			// Register driver
			con = DriverManager.getConnection(url, username, password);
			 System.out.println("Connected to Oracle Database!");
			//create connection
			String query = "insert into customer values (?,?,?,?,?,?)";
			// Create prepared statement
			stmt = con.prepareStatement(query);
			stmt.setLong(1, customer.getPhoneNumber());
			stmt.setString(2, customer.getName());
			stmt.setInt(3,customer.getAge());
			stmt.setString(4,customer.getGender().toString());
			stmt.setString(5,customer.getAddress());
			stmt.setInt(6,customer.getPlanId());
			// Execute query
			stmt.executeUpdate();
			LOGGER.info("Record inserted");
		} catch(Exception e) {
			LOGGER.log(Level.SEVERE, "Exception occur", e);
		} finally {
			try {
				//Close the prepared statement
				stmt.close();
				
				//Close the connection
				con.close();				
			} catch (Exception e) {
				LOGGER.log(Level.SEVERE, "Exception occurred in Update",e);
			}
		}
	}
	
@Override
public int remove(Long phoneNo) {
	int result =1;
	try (FileInputStream fis = new FileInputStream("src/main/resources/application.properties");){
		LOGGER.setLevel(Level.ALL);
		Properties p = new Properties();
		p.load(fis);
		String dname =(String) p.getProperty("JDBC_DRIVER");
		String url = (String) p.getProperty("JDBC_URL");
		String username = (String) p.get("USER");
		String password = (String) p.get("PASSWORD");
		
		Class.forName(dname);
		// Register driver
		con = DriverManager.getConnection(url, username, password);
		//create connection
		String query = "DELETE FROM customer WHERE PHONENUMBER= ?";
		// Create prepared statement
		stmt = con.prepareStatement(query);
		stmt.setLong(1, phoneNo);
		// Execute query
		result = stmt.executeUpdate();		
	} catch (Exception e) {
		LOGGER.log(Level.SEVERE, "Exception occur", e);
	} finally {
		try {
			// Close the prepared statement
			stmt.close();
		} catch (Exception e) {
			LOGGER.log(Level.SEVERE, "Exception occured in DELETE", e);
		}
	}
	return result;
	}

}
