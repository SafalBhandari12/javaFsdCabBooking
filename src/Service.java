import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Service {
    private List<Ride> rideList = new ArrayList<>();
    private List<User> userList = new ArrayList<>();
    private List<Booking> bookingList = new ArrayList<>();


    public void createRide(String pickupLocation, String dropoffLocation, int totalSeats, int availableSeats, double pricePerSeat, int driverId) {
          try(Connection con = Database.getConnection()){

              String query = """
                       INSERT INTO rides
                          (source, destination, total_seats, available_seats, fare, created_by)
                          VALUES (?, ?, ?, ?, ?, ?)
                      """;
              PreparedStatement ps = con.prepareStatement(query);
              ps.setString(1, pickupLocation);
              ps.setString(2, dropoffLocation);
              ps.setInt(3, totalSeats);
              ps.setInt(4, availableSeats);
              ps.setDouble(5, pricePerSeat);
              ps.setInt(6, driverId);
              ps.executeUpdate();
              System.out.println("✓ Ride created successfully. Ride ID: " + driverId);

          } catch (Exception e) {
              e.printStackTrace();
          }

        Ride newRide = new Ride(pickupLocation, dropoffLocation, totalSeats, availableSeats, pricePerSeat, driverId);
        rideList.add(newRide);
    }

    public void bookRide(Ride ride, User passenger, int numberOfSeats) {
        if (rideList.contains(ride)) {
            if (ride.availableSeats >= numberOfSeats) {
                double totalCost = numberOfSeats * ride.pricePerSeat;
                Booking booking = new Booking(passenger, ride, numberOfSeats, totalCost);
                bookingList.add(booking);
                ride.availableSeats -= numberOfSeats;
                System.out.println(" Booking confirmed. Total cost: ₹" + String.format("%.2f", totalCost));
            } else {
                System.out.println(" Insufficient seats. Only " + ride.availableSeats + " seats available");
            }
        } else {
            System.out.println(" Requested ride not found in system");
        }
    }

    public Ride findRideByLocation(String pickupLocation, String dropoffLocation) {
        for (Ride ride : rideList) {
            if (ride.dropoffLocation.equals(dropoffLocation) && ride.pickupLocation.equals(pickupLocation)) {
                return ride;
            }
        }
        return null;
    }


    public User registerUser(String username, String passwordHash, String email) {
        try(Connection con = Database.getConnection()){
            String query = "INSERT INTO users (username, password, email) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, username);
            ps.setString(2, passwordHash);
            ps.setString(3, email);
            ps.executeUpdate();
            System.out.println("✓ User registered successfully with username: " + username);
        }
        catch (Exception e){
            e.printStackTrace();
        }

        User newUser = new User(username, passwordHash, email);
        userList.add(newUser);
        return newUser;
    }

    public void updateVehicleDetails(String drivingLicense, String vehicleRegistration, User currentUser) {
        if (userList.contains(currentUser)) {
            currentUser.setDrivingLicense(drivingLicense);
            currentUser.setVehicleRegistration(vehicleRegistration);
            System.out.println("✓ Vehicle details updated for: " + currentUser.username);
        } else {
            System.out.println("✗ User not found in the system");
        }
    }

    public List<Booking> getBookings() {
        return bookingList;
    }

    public List<Ride> getRides() {
        return rideList;
    }

    public List<User> getUsers() {
        return userList;
    }









}
