// Класс для легковых автомобилей
class Car extends Vehicle {
    public Car(String licensePlate) {
        super(licensePlate);
    }
    @Override
    public boolean canFitInSpot(ParkingSpot spot) {
        // Легковой автомобиль может занимать место для легковых или грузовых автомобилей
        return spot instanceof CarSpot || spot instanceof TruckSpot;
    }
}



