import java.util.Random;
// Автоматическая генерация номера автомобиля
public class RandomUtil {
    private static final String CHARACTERS = "АБВГДЕЖЗИКЛМНОПРСТУФХЦЧШЩЫЭЮЯ";
    private static final String NUMBERS = "0123456789";
    private static final Random RANDOM = new Random();
    public static String generateLicensePlate() {
        StringBuilder licensePlate = new StringBuilder();
        // Генерация одной буквы
        for (int i = 0; i < 1; i++) {
            licensePlate.append(CHARACTERS.charAt(RANDOM.nextInt(CHARACTERS.length())));
        }
        // Генерация трех цифр
        for (int i = 0; i < 3; i++) {
            licensePlate.append(NUMBERS.charAt(RANDOM.nextInt(NUMBERS.length())));
        }
        // Генерация двух букв
        for (int i = 0; i < 2; i++) {
            licensePlate.append(CHARACTERS.charAt(RANDOM.nextInt(CHARACTERS.length())));
        }
        return licensePlate.toString();
    }
    public static boolean generateVehicleType() {
        // С вероятностью 50% генерируется легковой автомобиль
        return RANDOM.nextBoolean();
    }
    public static long generateParkingDuration() {
        // Генерация случайного времени парковки от 1 до 4 часов (от 3600 до 14400 секунд)
        return 3600 + RANDOM.nextInt(10800); // 3600 секунд = 1 час, 10800 секунд = 3 часа
    }
}
