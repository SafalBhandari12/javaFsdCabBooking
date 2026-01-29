// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {




    public static void main(String[] args) {

        Service carPoolService = new Service();

        // Register a driver
        carPoolService.registerUser("arjun_sharma", "$2b$12$kX7vL9mP4qRsT5nWxYzAb.uJzK3mNqRvPsT1uVwXyZaBcDeFgHiJi", "arjun.sharma@ridepool.com");

        // Register a passenger
        carPoolService.registerUser("priya_patel", "$2b$12$mL4nQ5rStUvWxYzAbCdEfG2hIjKlMnOpQrStUvWxYzAbCdEfGhIjK", "priya.patel@ridepool.com");

        // Create a ride from Connaught Place to Sector 62 Noida
        carPoolService.createRide("Connaught Place, New Delhi", "Sector 62, Noida", 4, 4, 350.50, 1);
        
        // Create another ride from Airport T3 to Gurugram
        carPoolService.createRide("Terminal 3, Indira Gandhi Airport", "Cyber Hub, Gurugram", 6, 5, 450.75, 1);
    }
}