package login;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import DBconnection.DBConnection;

public class LoginDBUtil {
	 public static boolean validate(Login login) {
	        boolean status = false;

	        try {
	            Connection con = DBConnection.getConnection();
	            String sql = "SELECT * FROM users WHERE email=? AND password=?";
	            PreparedStatement stmt = con.prepareStatement(sql);
	            stmt.setString(1, login.getEmail());
	            stmt.setString(2, login.getPassword());

	            ResultSet rs = stmt.executeQuery();
	            status = rs.next(); // returns true if a match is found
	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        return status;
	    }
	}