import java.time.Instant;

public class User {
    private String username;
    private String passwordHash;
    private String email;
    private String drivingLicense;
    private Instant licenseExpiration;
    private String vehicleRegistration;
    private Instant createdAt = Instant.now();

    public User(String username, String passwordHash, String email) {
        this.username = username;
        this.passwordHash = passwordHash;
        this.email = email;
    }

    @Override
    public String toString() {
        return "User{" +
                "username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }

    public String getVehicleRegistration() {
        return vehicleRegistration;
    }

    public void setVehicleRegistration(String vehicleRegistration) {
        this.vehicleRegistration = vehicleRegistration;
    }

    public Instant getLicenseExpiration() {
        return licenseExpiration;
    }

    public void setLicenseExpiration(Instant licenseExpiration) {
        this.licenseExpiration = licenseExpiration;
    }

    public String getDrivingLicense() {
        return drivingLicense;
    }

    public void setDrivingLicense(String drivingLicense) {
        this.drivingLicense = drivingLicense;
    }
}
