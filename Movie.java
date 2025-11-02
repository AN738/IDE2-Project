public class Movie extends MediaItem{
    // Private Fields
    private String director;
    private double duration; //Remember in hours
    private String ratingCode;


    //Constructor
    public Movie(String title, String genre, int year, String director, double duration, String ratingCode) {
        super(title, genre, year); //Calls parent constructor (MediaItem.Java)
        this.director = director;
        this.duration = duration;
        this.ratingCode = ratingCode;
    } // Ends our Constructor


    // Public Methods
    public boolean isLongMovie() {
        return duration > 2.5;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Director: " + director);
        System.out.println("Duration (hrs): " + duration);
        System.out.println("Rating Code: " + ratingCode);
        System.out.println("-------------------------------");
    }


    //Getters and Setters
    public String getDirector() {
        return director;
    }
    public void setDirector(String director) {
        this.director = director;
    }

    public double getDuration() {
        return duration;
    }
    public void setDuration(double duration) {
        this.duration = duration;
    }

    public String getRatingCode() {
        return ratingCode;
    }
    public void setRatingCode(String ratingCode) {
        this.ratingCode = ratingCode;
    }

}//Ends Movie Class