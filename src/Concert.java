public class Concert extends Event {
    private String artist;
    private String title;
    private String genre;

    public Concert(String title, String artist, String genre, String name, String date, int price, int maxCapacity) {
        super(name, date, price, maxCapacity);
        this.title = title;
        this.artist = artist;
        this.genre = genre;
    }

    public String getInfo() {
        return "Concert: |" + title + "| by " + artist + "| by [" + genre + "]\n"
                +"Date: " + date + "\n"
                +"Price: " + price + "kr\n"
                +"Booked: " + bookedTickets + "|" + maxCapacity + " tickets";
    }


}
