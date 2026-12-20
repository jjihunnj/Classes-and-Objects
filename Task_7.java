import java.util.Scanner;

class ExamStudent {
    String name;
    int mathScore, physicsScore, chemistryScore;

    ExamStudent(String name, int math, int physics, int chemistry) {
        this.name = name;
        this.mathScore = math;
        this.physicsScore = physics;
        this.chemistryScore = chemistry;
    }

    double average() {
        return (mathScore + physicsScore + chemistryScore) / 3.0;
    }

    boolean hasPassed() {
        return mathScore >= 50 && physicsScore >= 50 && chemistryScore >= 50;
    }
}

public class Task_7 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        for (int i = 0; i < n; i++) {
            ExamStudent s = new ExamStudent(
                    in.next(),
                    in.nextInt(),
                    in.nextInt(),
                    in.nextInt()
            );
            if (s.hasPassed()) {
                System.out.println(s.name + " " + s.average());
            }
        }
    }
}