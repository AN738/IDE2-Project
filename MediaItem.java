// MediaItem.java
// Parent class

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
    }//ends our constructor


    //Public Methods
    public void displayDetails() {
        System.out.println("Title: " + title);
        System.out.println("Genre: " + genre);
        System.out.println("Year: " + year);
        System.out.println("Rating: " + rating);
        System.out.println("Favorite: " + favorite);
    }

    public void toggleFavorite() {
        favorite = !favorite;
    }

    public void rateItem(double r) {
        if (r >= 0.0 && r <= 5.0) {
            rating = r;
        } else {
            System.out.println("Invalid Rating. Must be between 0 and 5.");
        }
    }

    public int yearsOld() {
        int currentYear = java.time.Year.now().getValue();
        return currentYear - year;
    }


    //Getters and Setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public int getYear() {
        return year;
    }
    public void setYear(int year) {
        this.year = year;
    }

    public double getRating() {
        return rating;
    }
    public void setRating(double rating) {
        this.rating = rating;
    }

    public boolean isFavorite() {
        return favorite;
    }
    public void setFavorite(boolean favorite) {
        this.favorite = favorite;
    }

} //Ends MediaItem Class