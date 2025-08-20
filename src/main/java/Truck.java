// Класс для грузовиков
class Truck extends Vehicle {
    public Truck(String licensePlate) {
        super(licensePlate);
    }
    @Override
    public boolean canFitInSpot(ParkingSpot spot) {
        return spot instanceof TruckSpot;
    }
}


