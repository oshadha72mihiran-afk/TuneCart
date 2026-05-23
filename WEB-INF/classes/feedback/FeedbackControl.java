package feedback;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import DBconnection.DBConnection;

public class FeedbackControl {
	private static boolean isSuccess;
	private static Connection con = null;
	private static Statement stmt = null;
	private static ResultSet rs = null;
	
	public static boolean insertdata (int userId, int songId,String type, int rating,String comment) {
		
		boolean isSuccess = false;
		try {
			
			con=DBConnection.getConnection();
			stmt=con.createStatement();
			
			
			 // SQL query to insert feedback
            String sql = "INSERT INTO feedback "+   //create_at  (idfeedback,Userid, Song_ID, rating, comment ) 
                         "VALUES (0,'" + userId + "', '" + songId + "','" + type + "', '" + rating + "', '" + comment + "',NOW())"; //

            int result = stmt.executeUpdate(sql);

            // Check if insert was successful
 //           isSuccess = (result > 0);
            if (result > 0) {
            	isSuccess = true;
            	
            }
            else {
            	isSuccess = false;
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            
        }

        return isSuccess;
	
	}
	
	
	

	
	public static List<FeedbackModel> getById(String id) {
	    int convertedID = Integer.parseInt(id);
	    ArrayList<FeedbackModel> fbList = new ArrayList<>();

	    try {
	        con = DBConnection.getConnection();
	        stmt = con.createStatement();

	        String sql = "SELECT * FROM feedback WHERE Userid = '" + convertedID + "'";
	        rs = stmt.executeQuery(sql);

	        while (rs.next()) {
	            int idfeedback = rs.getInt("idfeedback");
	            int userId = rs.getInt("Userid");
	            int songId = rs.getInt("Song_ID");
	            String type = rs.getString("Type"); // New field
	            int rating = rs.getInt("rating");
	            String comment = rs.getString("comment");
	            String createAt = rs.getString("create_at");

	            FeedbackModel feedback = new FeedbackModel(idfeedback, userId, songId, type ,rating, comment, createAt);
	            fbList.add(feedback);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return fbList;
	}
	
	public static List<FeedbackModel> getAllFeedback(){
		
		ArrayList<FeedbackModel> fbLists = new ArrayList<>();
		 try {
		        con = DBConnection.getConnection();
		        stmt = con.createStatement();

		        String sql = "SELECT * FROM feedback ";
		        rs = stmt.executeQuery(sql);

		        while (rs.next()) {
		            int idfeedback = rs.getInt("idfeedback");
		            int userId = rs.getInt("Userid");
		            int songId = rs.getInt("Song_ID");
		            String type = rs.getString("Type"); // New field
		            int rating = rs.getInt("rating");
		            String comment = rs.getString("comment");
		            String createAt = rs.getString("create_at");

		            FeedbackModel feedback = new FeedbackModel(idfeedback, userId, songId, type ,rating, comment, createAt);
		            fbLists.add(feedback);
		        }
		    } catch (Exception e) {
		        e.printStackTrace();
		    }

		    return fbLists;
		
		
	}
	
	
	public static boolean updatedata(int idfeedback,int userId,int songId,String type,int rating, String comment) {
		
		 try {
		        con = DBConnection.getConnection();
		        stmt = con.createStatement();

		     /*   String sql = "UPDATE feedback SET " +
	                     "Userid = '" + userId + "', " +
	                     "Song_ID = '" + songId + "', " +
	                     "Type = '" + type + "', " +
	                     "rating = '" + rating + "', " +
	                     "comment = '" + comment + "'" +
	                     "WHERE idfeedback = '" + idfeedback + "'";    */
		        
		        String sql = "UPDATE feedback SET " +
	                     "Userid = '" + userId + "', " +
	                     "Song_ID = '" + songId + "', " +
	                     "Type = '" + type + "', " +
	                     "rating = '" + rating + "', " +
	                     "comment = '" + comment + "', " +
	                     "create_at = NOW() " +  // Use NOW() to set the current timestamp
	                     "WHERE idfeedback = '" + idfeedback + "'";
		        
		        

		        
		        int rs = stmt.executeUpdate(sql);

		        if (rs > 0) {
		            isSuccess = true;
		        } else {
		            isSuccess = false;
		        }

		       
		        
		    } catch (Exception e) {
		        e.printStackTrace();
		    }

		    return isSuccess;
			
	}
	
	public static boolean deletedata(String idfeedback) {
		
		int convID=Integer.parseInt(idfeedback);
		try {
			
			con = DBConnection.getConnection();
	        stmt = con.createStatement();

	        String sql = "DELETE FROM feedback where idfeedback='"+convID+"'";
	        int rs = stmt.executeUpdate(sql);
	        
	        if (rs > 0) {
	            isSuccess = true;
	        } else {
	            isSuccess = false;
	        }
			
			
		}catch(Exception e) {
			 e.printStackTrace();
		}
		
		
		 return isSuccess;
	} 
	
	
}
