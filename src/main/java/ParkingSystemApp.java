public class ParkingSystemApp {
    public static void main(String[] args) {
        // Инициализация системы парковки с 6 местами для автомобилей, 2 для грузовиков
        ParkingSystem parkingSystem = new ParkingSystem(6, 2);
        // Автоматическая генерация автомобилей
        for (int i = 0; i < 10; i++) { // Генерация 10 автомобилей
            String licensePlate = RandomUtil.generateLicensePlate();
            boolean isCar = RandomUtil.generateVehicleType();
            Vehicle vehicle = parkingSystem.getVehicleByLicensePlate(licensePlate);
            if (vehicle == null) {
                long parkingDuration = RandomUtil.generateParkingDuration(); // Генерация случайного времени парковки
                if (isCar) {
                    vehicle = new Car(licensePlate);
                } else vehicle = new Truck(licensePlate);
                vehicle.setParkingDuration(parkingDuration);
                // Въезд автомобиля на парковку
                parkingSystem.enter(vehicle, parkingDuration);
                // Запуск потока автомобиля
                new VehicleThread(vehicle, parkingSystem).start();
                System.out.println("Автомобиль " + licensePlate + " добавлен в систему.");
            } else {
                System.out.println("Автомобиль " + licensePlate + " уже находится в системе.");
            }
            // Пауза между генерациями автомобилей
            try {
                Thread.sleep(1000); // Пауза между генерациями
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
