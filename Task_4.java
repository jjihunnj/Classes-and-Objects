import java.util.*;

class Temperature {
    String city;
    int value;

    Temperature(String city, int value) {
        this.city = city;
        this.value = value;
    }

    int getTemperature() {
        return value;
    }

    public String toString() {
        return city + " " + value;
    }
}

public class Task_4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        List<Temperature> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            list.add(new Temperature(in.next(), in.nextInt()));
        }

        int max = 0;
        for (Temperature t : list) {
            if (t.getTemperature() > max) {
                max = t.getTemperature();
            }
        }

        for (Temperature t : list) {
            if (t.getTemperature() == max) {
                System.out.println(t);
            }
        }
    }
}