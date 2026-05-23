package songs;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import DBconnection.DBConnection;

public class SongDBUtil {
	 public static Song getSongById(int id) {
	        try (Connection con = DBConnection.getConnection()) {
	            String sql = "SELECT * FROM songs WHERE id = ?";
	            PreparedStatement ps = con.prepareStatement(sql);
	            ps.setInt(1, id);
	            ResultSet rs = ps.executeQuery();

	            if (rs.next()) {
	                return new Song(
	                    rs.getInt("id"),
	                    rs.getString("title"),
	                    rs.getString("artist"),
	                    rs.getString("file_path"),
	                    rs.getDouble("price")
	                );
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return null;
	    }

	    public static ArrayList<Song> getAllSongs() {
	        ArrayList<Song> songs = new ArrayList<>();
	        try (Connection con = DBConnection.getConnection()) {
	            String sql = "SELECT * FROM songs";
	            PreparedStatement ps = con.prepareStatement(sql);
	            ResultSet rs = ps.executeQuery();

	            while (rs.next()) {
	                songs.add(new Song(
	                    rs.getInt("id"),
	                    rs.getString("title"),
	                    rs.getString("artist"),
	                    rs.getString("file_path"),
	                    rs.getDouble("price")
	                ));
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return songs;
	    }
	    public static boolean saveSong(Song song) {
	        try (Connection con = DBConnection.getConnection()) {
	            String sql = "INSERT INTO songs (title, artist, file_path, price) VALUES (?, ?, ?, ?)";
	            PreparedStatement ps = con.prepareStatement(sql);
	            ps.setString(1, song.getTitle());
	            ps.setString(2, song.getArtist());
	            ps.setString(3, song.getFilePath());
	            ps.setDouble(4, song.getPrice());
	            return ps.executeUpdate() > 0;
	        } catch (Exception e) {
	            e.printStackTrace();
	            return false;
	        }
	    }
	}