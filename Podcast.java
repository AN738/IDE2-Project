public class Podcast extends MediaItem {
    //Private fields
    private String host;
    private int episodes;
    private double avgLength;

    // Constructor
    public Podcast(String title, String genre, int year, String host, int episodes, double avgLength) {
        super(title, genre, year);
        this.host = host;
        this.episodes = episodes;
        this.avgLength = avgLength;
    }//ends our constructor

    //Public Methods

}//ends Podcast Class