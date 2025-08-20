import java.time.LocalDateTime;
import java.util.concurrent.locks.ReentrantLock;
import java.util.ArrayList;
import java.util.List;
// Класс для парковочных мест легковых автомобилей
class CarSpot extends ParkingSpot {
    private boolean available = true;
    private Vehicle occupyingVehicle;
    private final ReentrantLock lock = new ReentrantLock();
    @Override
    public boolean isAvailable() {
        lock.lock();
        try {
            return available;
        } finally {
            lock.unlock();
        }
    }
    @Override
    public void occupy(Vehicle vehicle, LocalDateTime entryTime) {
        lock.lock();
        try {
            occupyingVehicle = vehicle;
            available = false;
        } finally {
            lock.unlock();
        }
    }
    @Override
    public void leave() {
        lock.lock();
        try {
            occupyingVehicle = null;
            available = true;
        } finally {
            lock.unlock();
        }
    }
    @Override
    public List<Vehicle> getOccupyingVehicles() {
        lock.lock();
        try {
            List<Vehicle> vehicles = new ArrayList<>();
            if (occupyingVehicle != null) {
                vehicles.add(occupyingVehicle);
            }
            return vehicles;
        } finally {
            lock.unlock();
        }
    }
}

