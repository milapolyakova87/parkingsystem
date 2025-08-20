class VehicleThread extends Thread {
    private final Vehicle vehicle;
    private final ParkingSystem parkingSystem;
    public VehicleThread(Vehicle vehicle, ParkingSystem parkingSystem) {
        this.vehicle = vehicle;
        this.parkingSystem = parkingSystem;
    }
    @Override
    public void run() {
        try {
            vehicle.enterParking(parkingSystem);
            // Имитация времени парковки
            Thread.sleep(300); // Короткая задержка перед выездом
            int cost = parkingSystem.getParkingCost(vehicle);
            // Вывод стоимости парковки
            System.out.println("Стоимость парковки для автомобиля " + vehicle.getLicensePlate() + ": " + cost + " руб.");
            vehicle.exitParking(parkingSystem);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}