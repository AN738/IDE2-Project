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
    public double totalContentMinutes() {
        return episodes * avgLength;
    }

    public void promote() {
        System.out.println("Check out " + host + "'s latest episode of \"" + getTitle() + "\"!");
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Host: " + host);
        System.out.println("Episodes: " + episodes);
        System.out.println("Avg Length (min): " + avgLength);
        System.out.println("-------------------------------");
    }


    //Getters and Setters
    public String getHost() {
        return host;
    }

    public void setHost(String host) {
        this.host = host;
    }

    public int getEpisodes() {
        return episodes;
    }

    public void setEpisodes(int episodes) {
        this.episodes = episodes;
    }

    public double getAvgLength() {
        return avgLength;
    }

    public void setAvgLength(double avgLength) {
        this.avgLength = avgLength;
    }


}//ends Podcast Class