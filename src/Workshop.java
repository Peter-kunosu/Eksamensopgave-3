import java.util.ArrayList;

public class Workshop extends Event {
    private String instructor;
    private String topic;
    private boolean materials;
    private String title;


    public Workshop(String title, String instructor, String topic, boolean materials, String name, String date, int price, int maxCapacity) {
        super(name, date, price, maxCapacity);
        this.title = title;
        this.instructor = instructor;
        this.topic = topic;
        this.materials = materials;
    }

    public String getInfo(){
        return "Workshop: |" + title + "| \n" +
                "Instructor: " + instructor + "\n"+
                "Topic: " + topic + "\n"+
                "Materials included: " + (materials ? "Yes":"No") + "\n"+
                "Date: " + date + "\n"+
                "Price: " + price + "kr\n"+
                "Booked: " + bookedTickets + "|" + maxCapacity + " tickets";
    }
}
