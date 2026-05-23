package ishani;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import DBconnection.DBConnection;



public class Ishani_OnlineMusicStore_Control {
	public static boolean insertdata(String title, String artist, String priceStr, String file_path) {
	    boolean isSuccess = false;

	    try (Connection con = DBConnection.getConnection()) {
	        String sql = "INSERT INTO songs (title, artist, price, file_path) VALUES (?, ?, ?, ?)";
	        PreparedStatement ps = con.prepareStatement(sql);

	        float price = Float.parseFloat(priceStr);
	        ps.setString(1, title);
	        ps.setString(2, artist);
	        ps.setFloat(3, price);
	        ps.setString(4, file_path);

	        int result = ps.executeUpdate();
	        isSuccess = result > 0;

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return isSuccess;
	}


	    // Get song by ID
	    public static List<Ishani_OnlineMusicStore_Model> getById(String Id) {
	        List<Ishani_OnlineMusicStore_Model> song = new ArrayList<>();

	        try (Connection con = DBConnection.getConnection();
	             Statement stmt = con.createStatement()) {

	            int convertedID = Integer.parseInt(Id);
	            String sql = "SELECT * FROM songs WHERE id = " + convertedID;

	            ResultSet rs = stmt.executeQuery(sql);

	            while (rs.next()) {
	                int id = rs.getInt("id");
	                String song_Title = rs.getString("song_Title");
	                String artist = rs.getString("artist");
	                String price = rs.getString("price");
	                String file_Path = rs.getString("file_Path");

	                Ishani_OnlineMusicStore_Model mu = new Ishani_OnlineMusicStore_Model(id, song_Title, artist, price, file_Path);
	                song.add(mu);
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        return song;
	    }

	    // Get all songs
	    public static List<Ishani_OnlineMusicStore_Model> getAllSongs() {
	        List<Ishani_OnlineMusicStore_Model> songs = new ArrayList<>();

	        try (Connection con = DBConnection.getConnection();
	             Statement stmt = con.createStatement();
	             ResultSet rs = stmt.executeQuery("SELECT * FROM songs")) {

	            while (rs.next()) {
	            	 int id = rs.getInt("id");
	            	    String title = rs.getString("title");
	            	    String artist = rs.getString("artist");
	            	    String price = rs.getString("price");
	            	    String file_path = rs.getString("file_path");

	            	    Ishani_OnlineMusicStore_Model mu = new Ishani_OnlineMusicStore_Model(id, title, artist, price, file_path);
	            	    songs.add(mu);
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        return songs;
	    }

	    // Update Data
	    public static boolean updatedata(String id, String title, String artist, String priceStr, String file_Path) {
	        boolean isSuccess = false;

	        try (Connection con = DBConnection.getConnection()) {

	            String sql = "UPDATE songs SET title = ?, artist = ?, price = ?, file_path = ? WHERE id = ?";
	            PreparedStatement ps = con.prepareStatement(sql);

	            float price = Float.parseFloat(priceStr);
	            int songId = Integer.parseInt(id);

	            ps.setString(1, title);
	            ps.setString(2, artist);
	            ps.setFloat(3, price);
	            ps.setString(4, file_Path);
	            ps.setInt(5, songId);

	            int result = ps.executeUpdate();
	            isSuccess = result > 0;

	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        return isSuccess;
	    }

	    // Delete Data
	    public static boolean deletedata(String id) {
	        boolean isSuccess = false;

	        try (Connection con = DBConnection.getConnection()) {

	            String sql = "DELETE FROM songs WHERE id = ?";
	            PreparedStatement ps = con.prepareStatement(sql);
	            ps.setInt(1, Integer.parseInt(id));

	            int result = ps.executeUpdate();
	            isSuccess = result > 0;

	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        return isSuccess;
	    }
	}

