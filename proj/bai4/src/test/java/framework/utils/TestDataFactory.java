package framework.utils;

import java.util.Random;
import java.util.UUID;

/**
 * Factory để tạo dữ liệu ngẫu nhiên.
 * Tập trung tất cả logic sinh dữ liệu vào một chỗ, không scatter trong test class.
 */
public class TestDataFactory {
    private static final Random random = new Random();
    private static final String[] FIRST_NAMES = {
        "John", "Jane", "Michael", "Sarah", "David", "Emma", "Robert", "Lisa"
    };
    private static final String[] LAST_NAMES = {
        "Smith", "Johnson", "Williams", "Brown", "Jones", "Garcia", "Miller", "Davis"
    };

    private TestDataFactory() {
    }

    /**
     * Sinh tên đầu ngẫu nhiên.
     */
    public static String randomFirstName() {
        return FIRST_NAMES[random.nextInt(FIRST_NAMES.length)];
    }

    /**
     * Sinh tên cuối ngẫu nhiên.
     */
    public static String randomLastName() {
        return LAST_NAMES[random.nextInt(LAST_NAMES.length)];
    }

    /**
     * Sinh mã bưu điện ngẫu nhiên (5 chữ số).
     */
    public static String randomPostalCode() {
        return String.format("%05d", random.nextInt(100000));
    }

    /**
     * Sinh email ngẫu nhiên.
     */
    public static String randomEmail() {
        return "user_" + UUID.randomUUID().toString().substring(0, 8) + "@test.com";
    }

    /**
     * Sinh số điện thoại ngẫu nhiên.
     */
    public static String randomPhoneNumber() {
        return String.format("(%03d) %03d-%04d", 
            random.nextInt(1000), random.nextInt(1000), random.nextInt(10000));
    }

    /**
     * Sinh địa chỉ ngẫu nhiên.
     */
    public static String randomAddress() {
        return random.nextInt(10000) + " Main Street, City, State 12345";
    }

    /**
     * Sinh số ngẫu nhiên trong range.
     */
    public static int randomNumberBetween(int min, int max) {
        return random.nextInt(max - min + 1) + min;
    }

    /**
     * Sinh string ngẫu nhiên.
     */
    public static String randomString(int length) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }
        return sb.toString();
    }

    /**
     * Sinh số điện thoại mobile ngẫu nhiên.
     */
    public static String randomMobileNumber() {
        return "0" + String.format("%02d-%03d-%04d", 
            random.nextInt(100), random.nextInt(1000), random.nextInt(10000));
    }
}
