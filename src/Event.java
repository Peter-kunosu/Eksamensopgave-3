public abstract class Event {
    protected String name;
    protected String date;
    protected int price;
    protected int maxCapacity;
    protected int bookedTickets;

    public Event(String name, String date, int price, int maxCapacity) {
        this.name = name;
        this.date = date;
        this.price = price;
        this.maxCapacity = maxCapacity;
        this.bookedTickets = 0;
    }

    public void addBooking(int amount) {
        if (amount <= 0) {
            System.out.println("Amount must be greater than 0.");
            return;
        }
        if (bookedTickets + amount > maxCapacity) {
            System.out.println("There isn't enough tickets available.");
            return;
        }
        bookedTickets += amount;
    }

    public boolean isSoldOut(){
        return bookedTickets >= maxCapacity;
    }

    public int getBookedTickets() {
        return bookedTickets;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public String getName() {
        return name;
    }

    public abstract String getInfo();

}
