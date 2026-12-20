import java.util.Scanner;

class Fraction {
    int numerator, denominator;

    Fraction(int n, int d) {
        numerator = n;
        denominator = d;
    }

    // НОД (алгоритм Евклида)
    static int gcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            int t = b;
            b = a % b;
            a = t;
        }
        return a;
    }

    // Сложение двух дробей
    static Fraction add(Fraction f1, Fraction f2) {
        int num = f1.numerator * f2.denominator + f2.numerator * f1.denominator;
        int den = f1.denominator * f2.denominator;
        int g = gcd(num, den);
        return new Fraction(num / g, den / g);
    }

    public String toString() {
        return numerator + "/" + denominator;
    }
}

public class Task_8 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Fraction f1 = new Fraction(in.nextInt(), in.nextInt());
        Fraction f2 = new Fraction(in.nextInt(), in.nextInt());
        System.out.println(Fraction.add(f1, f2));
    }
}