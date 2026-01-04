import java.util.ArrayList;

public class EventManager {
    private ArrayList<Event> events;

    public EventManager() {
        events = new ArrayList<>();
    }

    public void addEvent (Event e){
        events.add(e);
    }

    public void bookTicket(Event e, int amount){
        e.addBooking(amount);
    }

    public void printSummary() {
        for (Event e : events) {
            System.out.println(e.getInfo());
            if (e.isSoldOut()) {
                System.out.println("Status: Sold Out!");
            } else {
                System.out.println("Status: Not Sold Out!");
            }
            System.out.println("-------------------------------");
        }
    }

    public Event getMostPopular() {
        if (events.isEmpty()) {
            return null;
        }

        Event mostPopular = events.get(0);

        for (Event e : events) {
            if (e.getBookedTickets() > mostPopular.getBookedTickets()) {
                mostPopular = e;
            }
        }
        return mostPopular;
    }
}
