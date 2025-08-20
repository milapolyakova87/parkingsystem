import java.util.Objects;
import java.util.concurrent.locks.ReentrantLock;
// Аьстрактный класс-родитель для любых автомобилей
abstract class Vehicle {
    private final String licensePlate;
    private long parkingDuration;
    private int discount; // Скидка для автомобиля
    private final ReentrantLock lock = new ReentrantLock();
    public Vehicle(String licensePlate) {
        this.licensePlate = licensePlate;
        this.discount = 0;
    }
    public String getLicensePlate() {
        return licensePlate;
    }
    public long getParkingDuration() {
        return parkingDuration;
    }
    public void setParkingDuration(long parkingDuration) {
        this.parkingDuration = parkingDuration;
    }
    public int getDiscount() {
        return discount;
    }
    public void setDiscount(int discount) {
        this.discount = discount;
    }
    public abstract boolean canFitInSpot(ParkingSpot spot);
    public void enterParking(ParkingSystem parkingSystem) {
        lock.lock();
        try {
            parkingSystem.enter(this, parkingDuration);
            // Скидка 10 рублей при повторном въезде
            if (discount == 0) {
                setDiscount(10);
            }
        } finally {
            lock.unlock();
        }
    }
    public void exitParking(ParkingSystem parkingSystem) {
        lock.lock();
        try {
            parkingSystem.exit(this);
        } finally {
            lock.unlock();
        }
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Vehicle vehicle = (Vehicle) o;
        return Objects.equals(licensePlate, vehicle.licensePlate);
    }
    @Override
    public int hashCode() {
        return Objects.hash(licensePlate);
    }
}
