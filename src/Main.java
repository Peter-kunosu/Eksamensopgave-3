//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        EventManager em = new EventManager();

        Concert c = new Concert(
                "Rock Night",
                "Arctic Monkeys",
                "Rock",
                "Concert Event",
                "2025-05-15",
                450,
                2500
        );

        Workshop w  = new Workshop(
                "Introduction to Java",
                "Sarah Johnson",
                "Programming",
                true,
                "Workshop Event",
                "2025-06-01",
                1200,
                15
        );

        em.addEvent(c);
        em.addEvent(w);

        em.bookTicket(c, 100);
        em.bookTicket(w, 6);

        em.printSummary();

        Event popular = em.getMostPopular();
        System.out.println("Most popular event: " + popular.getInfo());
    }
}