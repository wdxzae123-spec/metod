import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        System.out.println("Задача 1:");
        checkLeapYear(2021);

        System.out.println("Задача 2:");
        int currentYear = LocalDate.now().getYear();
        recommendApp(0, 2014);
        recommendApp(1, 2023);
        recommendApp(0, currentYear);

        System.out.println("Задача 3:");
        calculateDeliveryDays(95);
    }
    public static void checkLeapYear(int year) {
        boolean isLeap = (year % 4 == 0) && (year % 100 != 0 || year % 400 == 0);
        if (isLeap) {
            System.out.println(year + " год — високосный год");
        } else {
            System.out.println(year + " год — невисокосный год");
        }
    }
    public static void recommendApp(int osType, int deviceYear) {
        int currentYear = LocalDate.now().getYear();
        boolean isOldDevice = deviceYear < currentYear;

        String osName;
        if (osType == 0) {
            osName = "iOS";
        } else if (osType == 1) {
            osName = "Android";
        } else {
            System.out.println("Неизвестная операционная система");
            return;
        }

        if (isOldDevice) {
            System.out.println("Установите облегченную версию приложения для " + osName + " по ссылке");
        } else {
            System.out.println("Установите приложение для " + osName + " по ссылке");
        }
    }
    public static void calculateDeliveryDays(int distance) {
        int days;
        if (distance <= 20) {
            days = 1;
        } else if (distance <= 60) {
            days = 2;
        } else if (distance <= 100) {
            days = 3;
        } else {
            System.out.println("Доставки нет");
            return;
        }
        System.out.println("Потребуется дней: " + days);
    }
}

