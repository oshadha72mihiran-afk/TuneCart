package user;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import DBconnection.DBConnection;

public class UserDBUtil {
	 public static User getUserByEmail(String email) {
	        try (Connection con = DBConnection.getConnection()) {
	            String sql = "SELECT * FROM users WHERE email = ?";
	            PreparedStatement ps = con.prepareStatement(sql);
	            ps.setString(1, email);
	            ResultSet rs = ps.executeQuery();

	            if (rs.next()) {
	                return new User(
	                    rs.getInt("id"),
	                    rs.getString("email"),
	                    rs.getString("password"),
	                    rs.getString("name"),
	                    rs.getInt("age"),
	                    rs.getString("address"),
	                    rs.getDate("dob"),
	                    rs.getString("nic"),
	                    rs.getString("user_type")
	                );
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return null;
	    }

	    public static boolean updateUserFromAdmin(User user) {
	        try (Connection con = DBConnection.getConnection()) {
	            String sql = "UPDATE users SET name=?, age=?, nic=?, dob=?, address=?, user_type=? WHERE id=?";
	            PreparedStatement ps = con.prepareStatement(sql);
	            ps.setString(1, user.getName());
	            ps.setInt(2, user.getAge());
	            ps.setString(3, user.getNic());
	            ps.setDate(4, user.getDob());
	            ps.setString(5, user.getAddress());
	            ps.setString(6, user.getUserType());
	            ps.setInt(7, user.getId());

	            return ps.executeUpdate() > 0;
	        } catch (Exception e) {
	            e.printStackTrace();
	            return false;
	        }
	    }

	    public static boolean insertUserFromAdmin(User user) {
	        try (Connection con = DBConnection.getConnection()) {
	            String sql = "INSERT INTO users (email, password, username, name, age, address, dob, nic, user_type) " +
	                         "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
	            PreparedStatement ps = con.prepareStatement(sql);
	            ps.setString(1, user.getEmail());
	            ps.setString(2, user.getPassword());
	            ps.setString(3, user.getUserName()); // <-- Fix for your error
	            ps.setString(4, user.getName());
	            ps.setInt(5, user.getAge());
	            ps.setString(6, user.getAddress());
	            ps.setDate(7, user.getDob());
	            ps.setString(8, user.getNic());
	            ps.setString(9, user.getUserType());

	            return ps.executeUpdate() > 0;
	        } catch (Exception e) {
	            e.printStackTrace();
	            return false;
	        }
	    }


	    public static boolean emailExists(String email) {
	        try (Connection con = DBConnection.getConnection()) {
	            String sql = "SELECT id FROM users WHERE email = ?";
	            PreparedStatement ps = con.prepareStatement(sql);
	            ps.setString(1, email);
	            ResultSet rs = ps.executeQuery();
	            return rs.next();
	        } catch (Exception e) {
	            e.printStackTrace();
	            return true; // assume true to avoid duplicate insert if error occurs
	        }
	    }

	    public static List<User> getAllUsers() {
	        List<User> users = new ArrayList<>();
	        try (Connection con = DBConnection.getConnection()) {
	            String sql = "SELECT * FROM users";
	            PreparedStatement ps = con.prepareStatement(sql);
	            ResultSet rs = ps.executeQuery();

	            while (rs.next()) {
	                User user = new User(
	                    rs.getInt("id"),
	                    rs.getString("email"),
	                    rs.getString("password"),
	                    rs.getString("name"),
	                    rs.getInt("age"),
	                    rs.getString("address"),
	                    rs.getDate("dob"),
	                    rs.getString("nic"),
	                    rs.getString("user_type")
	                );
	                users.add(user);
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return users;
	    }

	    public static boolean updateUserProfile(User user) {
	        try (Connection con = DBConnection.getConnection()) {
	            String sql = "UPDATE users SET name=?, age=?, nic=?, dob=?, address=? WHERE email=?";
	            PreparedStatement ps = con.prepareStatement(sql);
	            ps.setString(1, user.getName());
	            ps.setInt(2, user.getAge());
	            ps.setString(3, user.getNic());
	            ps.setDate(4, user.getDob());
	            ps.setString(5, user.getAddress());
	            ps.setString(6, user.getEmail());
	            return ps.executeUpdate() > 0;
	        } catch (Exception e) {
	            e.printStackTrace();
	            return false;
	        }
	    }
	}