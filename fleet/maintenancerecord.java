package fleet;

import java.time.LocalDateTime;

public class maintenancerecord {
    private final LocalDateTime date;
    private  double mileage;

    public maintenancerecord( double mileage) {
        this.date = LocalDateTime.now();
        this.mileage = mileage;
    }

    public LocalDateTime getDate() {
        return date;
    }
    public double getMileage() {
        return mileage;
    }




    @Override
    public String toString() {
        java.time.format.DateTimeFormatter fmt =
                java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return "Maintenance at " + mileage + " km on " + date.format(fmt);
    }
}
