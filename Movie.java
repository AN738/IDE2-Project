public class Movie {
    // Private Fields
    private String director;
    private double duration; //Remember in hours
    private String ratingCode;

    //Constructor
    public Movie(String title, String genre, int year, String director, double duration, String ratingCode) {
        super(title, genre, year);
        this.director = director;
        this.duration = duration;
        this.ratingCode = ratingCode;
    } // Ends our Constructor


}
