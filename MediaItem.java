public class MediaItem {
    //Private fields
    private String title;
    private String genre;
    private int year;
    private double rating;
    private boolean favorite;

    //Constructor
    public MediaItem(String title, String genre, int year) {
        this.title = title;
        this.genre = genre;
        this.year = year;
        this.rating = 0.0;
        this.favorite = false;
    }
}