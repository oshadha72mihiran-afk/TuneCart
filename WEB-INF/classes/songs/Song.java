package songs;

public class Song {
	private int id;
    private String title;
    private String artist;
    private String filePath;
    private double price;

    public Song(int id, String title, String artist, String filePath, double price) {
        this.id = id;
        this.title = title;
        this.artist = artist;
        this.filePath = filePath;
        this.price = price;
    }

    public double getPrice() { return price; }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getArtist() { return artist; }
    public String getFilePath() { return filePath; }
}