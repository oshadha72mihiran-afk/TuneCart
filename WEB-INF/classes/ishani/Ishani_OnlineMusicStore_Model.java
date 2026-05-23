package ishani;

public class Ishani_OnlineMusicStore_Model {
    
    private int id;
    private String title;
    private String artist;
    private String price;
    private String file_path;
    
    public Ishani_OnlineMusicStore_Model(int id, String title, String artist, String price, String file_path) {
        this.id = id;
        this.title = title;
        this.artist = artist;
        this.price = price;
        this.file_path = file_path;
    }

    // Getters & Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getFile_path() {
        return file_path;
    }

    public void setFile_path(String file_path) {
        this.file_path = file_path;
    }
}