import java.util.Map;
import java.util.HashMap;
import java.time.LocalDateTime;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.ArrayList;
import java.util.List;
class ParkingSystem {
    private static final int FREE_TIME = 5; // Бесплатное время парковки в секундах
    private static final int MINUTE_RATE = 10; // Стоимость парковки в рублях за минуту
    private final List<ParkingSpot> spots;
    private final Map<String, Vehicle> vehicles = new HashMap<>(); // Хранение автомобилей
    private final ReentrantLock lock = new ReentrantLock();
    private static final Logger logger = Logger.getLogger(ParkingSystem.class.getName());
    public ParkingSystem(int numCarSpots, int numTruckSpots) {
        spots = new ArrayList<>();
        for (int i = 0; i < numCarSpots; i++) {
            spots.add(new CarSpot());
        }
        for (int i = 0; i < numTruckSpots; i++) {
            spots.add(new TruckSpot());
        }
    }
    public Vehicle getVehicleByLicensePlate(String licensePlate) {
        return vehicles.get(licensePlate);
    }
    public void enter(Vehicle vehicle, long parkingDuration) {
        lock.lock();
        try {
            String licensePlate = vehicle.getLicensePlate();

            if (vehicles.containsKey(licensePlate)) {
                return;
            }
            vehicles.put(licensePlate, vehicle);
            vehicle.setParkingDuration(parkingDuration);
            logger.log(Level.INFO, "Автомобиль {0} въезжает на парковку.", licensePlate);
            logger.log(Level.INFO, "Время парковки: {0} секунд для автомобиля: {1}",
                    new Object[]{vehicle.getParkingDuration(), licensePlate});
            boolean parked = false;
            for (ParkingSpot spot : spots) {
                if (spot.isAvailable() && spot.canAccommodate(vehicle)) {
                    spot.occupy(vehicle, LocalDateTime.now());
                    parked = true;
                    break;
                }
            }

            if (!parked) {
                vehicles.remove(licensePlate); // Удаляем автомобиль, если он не припарковался
                logger.log(Level.INFO, "Нет доступных парковочных мест для автомобиля: {0}", licensePlate);
            }
        } finally {
            lock.unlock();
        }
    }
    public void exit(Vehicle vehicle) {
        lock.lock();
        try {
            String licensePlate = vehicle.getLicensePlate();
            for (ParkingSpot spot : spots) {
                if (spot.getOccupyingVehicles().contains(vehicle)) {
                    spot.leave();
                    vehicles.remove(licensePlate);
                    logger.log(Level.INFO, "Автомобиль {0} выезжает с парковки.", licensePlate);
                    break;
                }
            }
        } finally {
            lock.unlock();
        }
    }
    public int getParkingCost(Vehicle vehicle) {
        lock.lock();
        try {
            String licensePlate = vehicle.getLicensePlate();
            for (ParkingSpot spot : spots) {
                List<Vehicle> occupyingVehicles = spot.getOccupyingVehicles();
                if (occupyingVehicles.contains(vehicle)) {
                    long parkingDuration = vehicle.getParkingDuration();
                    int cost = calculateCost(parkingDuration, vehicle);
                    logger.log(Level.INFO, "Стоимость парковки для автомобиля {0}: {1} руб.",
                            new Object[]{licensePlate, cost});
                    return cost;
                }
            }
            logger.log(Level.INFO, "Автомобиль {0} не найден на парковке.", licensePlate);
        } finally {
            lock.unlock();
        }
        return 0;
    }
    private int calculateCost(long parkingDuration, Vehicle vehicle) {
        int cost = 0;
        if (parkingDuration > FREE_TIME) {
            long billableTime = parkingDuration - FREE_TIME;
            long billableMinutes = billableTime / 60;
            cost = (int) (billableMinutes * MINUTE_RATE);
            logger.log(Level.INFO, "Автомобиль занял парковку на {0} минут", billableMinutes);
        }
        int discount = vehicle.getDiscount();
        cost = Math.max(0, cost - discount);
        return cost;
    }
}