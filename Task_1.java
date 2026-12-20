import java.util.*;

class Student{
    int grade;
    String name, surname;

    void print(){
        if(grade > 75){
        System.out.println(this.name + " " + this.surname + " " + this.grade);
        }
    }
}
public class Task_1 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int count = in.nextInt();
        ArrayList<Student> students = new ArrayList<>();
        for(int i = 0; i < count; i++){
            Student s = new Student();
            s.name = in.next();
            s.surname = in.next();
            s.grade = in.nextInt();
            students.add(s);
        }

        for(Student s:students){
            s.print();
        }


    }

}
