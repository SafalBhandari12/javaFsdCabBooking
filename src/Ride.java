
public class Ride {
    public String pickupLocation;
    public String dropoffLocation;
    public int totalSeats;
    public int availableSeats;
    public double pricePerSeat;
    public int driverId;

    public Ride(String pickupLocation, String dropoffLocation, int totalSeats, int availableSeats, double pricePerSeat, int driverId) {
        this.pickupLocation = pickupLocation;
        this.dropoffLocation = dropoffLocation;
        this.totalSeats = totalSeats;
        this.availableSeats = Math.min(availableSeats, totalSeats);
        this.pricePerSeat = pricePerSeat;
        this.driverId = driverId;
    }

    @Override
    public String toString() {
        return "Ride{" +
                "pickupLocation='" + pickupLocation + '\'' +
                ", dropoffLocation='" + dropoffLocation + '\'' +
                ", totalSeats=" + totalSeats +
                ", availableSeats=" + availableSeats +
                ", pricePerSeat=" + pricePerSeat +
                ", driverId=" + driverId +
                '}';
    }
}
