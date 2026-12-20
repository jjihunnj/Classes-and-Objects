import java.util.*;

class Employee {
    String name;
    int salary;

    Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }
}

public class Task_9 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        List<Employee> list = new ArrayList<>();
        int sum = 0;

        for (int i = 0; i < n; i++) {
            Employee e = new Employee(in.next(), in.nextInt());
            list.add(e);
            sum += e.salary;
        }

        double avg = (double) sum / n;

        for (Employee e : list) {
            if (e.salary > avg) {
                System.out.println(e.name);
            }
        }
    }
}