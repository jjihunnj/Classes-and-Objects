import java.util.*;

class Date {
    int day, month, year;

    Date(int day, int month, int year) {
        if (isValidDate(day, month, year)) {
            this.day = day;
            this.month = month;
            this.year = year;
        } else {
            this.day = 1;
            this.month = 1;
            this.year = 2000;
            System.out.println("Невалидная дата. Установлена 1.1.2000");
        }
    }

    static boolean isValidDate(int d, int m, int y) {
        if (y < 1 || y > 9999 || m < 1 || m > 12 || d < 1) return false;

        int[] days = {0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        if (isLeap(y)) days[2] = 29;

        return d <= days[m];
    }

    static boolean isLeap(int y) {
        return (y % 4 == 0 && y % 100 != 0) || (y % 400 == 0);
    }

    boolean updateDate(int d, int m, int y) {
        if (isValidDate(d, m, y)) {
            day = d;
            month = m;
            year = y;
            return true;
        }
        System.out.println("Нельзя обновить на невалидную дату");
        return false;
    }

    String getDayOfWeek() {
        int q = day;
        int m = month;
        int y = year;

        if (m < 3) {
            m += 12;
            y--;
        }

        int k = y % 100;
        int j = y / 100;
        int h = (q + (13 * (m + 1)) / 5 + k + k / 4 + j / 4 + 5 * j) % 7;

        String[] days = {"Saturday", "Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday"};
        return days[h];
    }

    int calculateDifference(Date other) {
        return Math.abs(toDays() - other.toDays());
    }

    int toDays() {
        int total = 0;
        for (int y = 1; y < year; y++) {
            total += isLeap(y) ? 366 : 365;
        }

        int[] days = {0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        if (isLeap(year)) days[2] = 29;

        for (int m = 1; m < month; m++) {
            total += days[m];
        }
        total += day;
        return total;
    }

    void printDate() {
        String[] months = {"", "January", "February", "March", "April", "May", "June",
                "July", "August", "September", "October", "November", "December"};
        System.out.println(months[month] + " " + day + ", " + year);
    }

    // Метод для сравнения (без implements)
    int compareTo(Date other) {
        if (year != other.year) return year - other.year;
        if (month != other.month) return month - other.month;
        return day - other.day;
    }

    public String toString() {
        return day + "." + month + "." + year;
    }
}

public class Task_11 {
    public static void main(String[] args) {
        // Создание дат
        Date d1 = new Date(15, 3, 2023);
        Date d2 = new Date(29, 2, 2024);
        Date d3 = new Date(29, 2, 2023);
        Date d4 = new Date(31, 4, 2021);

        System.out.println(d1);
        System.out.println(d2);
        System.out.println(d3);
        System.out.println(d4);

        // Обновление
        System.out.println("\nОбновление:");
        d1.updateDate(25, 12, 2025);
        d1.printDate();
        d1.updateDate(30, 2, 2025);

        // День недели
        System.out.println("\nДень недели:");
        Date today = new Date(20, 12, 2026);
        System.out.println(today + " — " + today.getDayOfWeek());

        // Разница
        System.out.println("\nРазница:");
        Date a = new Date(1, 1, 2024);
        Date b = new Date(1, 3, 2024);
        System.out.println(a.calculateDifference(b) + " дней");

        // Сортировка через Comparator
        System.out.println("\nСортировка:");
        ArrayList<Date> list = new ArrayList<>();
        list.add(new Date(15, 6, 2023));
        list.add(new Date(1, 1, 2020));
        list.add(new Date(31, 12, 2025));
        list.add(new Date(5, 3, 2023));
        list.add(new Date(15, 6, 2022));

        Collections.sort(list, new Comparator<Date>() {
            public int compare(Date d1, Date d2) {
                return d1.compareTo(d2);
            }
        });

        for (Date d : list) {
            System.out.println(d);
        }
    }
}