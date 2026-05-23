package songs;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import DBconnection.DBConnection;

public class PurchaseDBUtil {
	 // Insert a new purchase
    public static boolean addPurchase(String email, int songId, String cardNumber, String cardName, String expiry, String cvv) {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "INSERT INTO purchases (user_email, song_id, card_number, card_name, expiry_date, cvv) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, email);
            ps.setInt(2, songId);
            ps.setString(3, cardNumber);
            ps.setString(4, cardName);
            ps.setString(5, expiry);
            ps.setString(6, cvv);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Get all purchased song IDs by user
    public static ArrayList<Integer> getPurchasedSongs(String email) {
        ArrayList<Integer> purchasedSongs = new ArrayList<>();
        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT song_id FROM purchases WHERE user_email = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                purchasedSongs.add(rs.getInt("song_id"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return purchasedSongs;
    }

    // Delete a purchase record
    public static boolean deletePurchase(String email, int songId) {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "DELETE FROM purchases WHERE user_email = ? AND song_id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, email);
            ps.setInt(2, songId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}