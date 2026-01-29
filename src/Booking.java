public class Booking {
    private User passenger;
    private Ride ride;
    private int numberOfSeats;
    private double totalCost;

    public Booking(User passenger, Ride ride, int numberOfSeats, double totalCost) {
        this.passenger = passenger;
        this.ride = ride;
        this.numberOfSeats = numberOfSeats;
        this.totalCost = totalCost;
    }

    public User getPassenger() { return passenger; }
    public Ride getRide() { return ride; }
    public int getNumberOfSeats() { return numberOfSeats; }
    public double getTotalCost() { return totalCost; }

}
