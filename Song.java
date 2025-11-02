public class Song extends MediaItem {
    //Private Fields
    private String artist;
    private double length;
    private String album;


    //Constructor
    public Song(String title, String genre, int year, String artist, double length, String album) {
        super(title, genre, year);
        this.artist = artist;
        this.length = length;
        this.album = album;
    }// Ends our Constructor


    //Public methods
    public void playSample() {
        System.out.println("Playing sample of \"" + getTitle() + "\" by " + artist + "...");
    }

    public boolean isFromAlbum(String albumName) {
        return this.album.equalsIgnoreCase(albumName);
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Artist: " + artist);
        System.out.println("length (min): " + length);
        System.out.println("Album: " + album);
        System.out.println("-------------------------------");
    }


    // Getters and Setters
    public String getArtist() {
        return artist;
    }
    public void setArtist(String artist) {
        this.artist = artist;
    }

    public double getLength() {
        return length;
    }
    public void setLength(double length) {
        this.length = length;
    }

    public String getAlbum() {
        return album;
    }
    public void setAlbum(String album) {
        this.album = album;
    }

} //Ends our Song class