import java.time.LocalDateTime;
import java.util.List;
abstract class ParkingSpot {
    private boolean available;
    public ParkingSpot() {
        this.available = true;
    }
    public boolean isAvailable() {
        return available;
    }
    public void occupy(Vehicle vehicle, LocalDateTime entryTime) {
        this.available = false;
    }
    public void leave() {
        this.available = true;
    }
    public abstract List<Vehicle> getOccupyingVehicles();
    // Проверка, может ли автомобиль занять данное парковочное место
    public boolean canAccommodate(Vehicle vehicle) {
        return vehicle.canFitInSpot(this);
    }
}

