import java.time.LocalDateTime;
import java.util.concurrent.locks.ReentrantLock;
import java.util.ArrayList;
import java.util.List;
class TruckSpot extends ParkingSpot {
    private boolean available = true;
    private final List<Vehicle> occupyingVehicles = new ArrayList<>();
    private final ReentrantLock lock = new ReentrantLock();
    @Override
    public boolean isAvailable() {
        lock.lock();
        try {
            return available && occupyingVehicles.size() < 2;
        } finally {
            lock.unlock();
        }
    }
    @Override
    public void occupy(Vehicle vehicle, LocalDateTime entryTime) {
        lock.lock();
        try {
            if (isAvailable() && vehicle instanceof Car) {
                occupyingVehicles.add(vehicle);
                available = occupyingVehicles.size() < 2;
            } else if (occupyingVehicles.isEmpty()) {
                occupyingVehicles.add(vehicle);
                available = false;
            }
        } finally {
            lock.unlock();
        }
    }
    @Override
    public void leave() {
        lock.lock();
        try {
            if (!occupyingVehicles.isEmpty()) {
                occupyingVehicles.remove(occupyingVehicles.size() - 1);
                available = occupyingVehicles.isEmpty();
            }
        } finally {
            lock.unlock();
        }
    }
    @Override
    public List<Vehicle> getOccupyingVehicles() {
        lock.lock();
        try {
            return new ArrayList<>(occupyingVehicles);
        } finally {
            lock.unlock();
        }
    }
}