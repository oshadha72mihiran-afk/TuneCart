package feedback;

public class FeedbackModel {
	private int idfeedback;
    private int userId;
    private int songId;
    private String type; // New field for feedback type
    private int rating;
    private String comment;
    private String createAt; // or use java.sql.Timestamp
    
    // Constructors
    public FeedbackModel() {}

    public FeedbackModel(int idfeedback, int userId, int songId,String type, int rating, String comment, String createAt) {
        this.idfeedback = idfeedback;
        this.userId = userId;
        this.songId = songId;
        this.type = type;
        this.rating = rating;
        this.comment = comment;
        this.createAt = createAt;
    }

    // Getters and Setters
    public int getIdfeedback() {
        return idfeedback;
    }

    public void setIdfeedback(int idfeedback) {
        this.idfeedback = idfeedback;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getSongId() {
        return songId;
    }

    public void setSongId(int songId) {
        this.songId = songId;
    }
    
 // New getter and setter for feedbackType
    public String gettype() {
        return type;
    }

    public void settype(String type) {
        this.type = type;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public String getCreateAt() {
        return createAt;
    }

    public void setCreateAt(String createAt) {
        this.createAt = createAt;
    }

  /*  @Override
    public String toString() {
        return "FeedbackModel{" +
                "idfeedback=" + idfeedback +
                ", userId=" + userId +
                ", songId=" + songId +
                ", rating=" + rating +
                ", comment='" + comment + '\'' +
                ", createAt='" + createAt + '\'' +
                '}';
    }
	
	
	*/

}