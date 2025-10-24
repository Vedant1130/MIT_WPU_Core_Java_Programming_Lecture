import java.util.Scanner;

interface CalculateResult {
    void calculatetotal();

    void calculateper();

    void calculategrade();
}

class Student implements CalculateResult {
    String name;
    int m1, m2, m3, m4, m5, tot;
    double per;

    Student(String name, int m1, int m2, int m3, int m4, int m5) {
        this.name = name;
        this.m1 = m1;
        this.m2 = m2;
        this.m3 = m3;
        this.m4 = m4;
        this.m5 = m5;

    }

    public void calculatetotal() {
        tot = m1 + m2 + m3 + m4 + m5;
    }

    public void calculateper() {
        per = tot / 5;
    }

    public void calculategrade() {
        System.out.println("Total marks:" + tot);
        System.out.println("Percentage:" + per);

        if (per >= 90) {
            System.out.println("Student is passed with A+ Grade");
        } else if (per >= 80 && per < 90) {
            System.out.println("Student is passed with A Grade");
        } else if (per >= 70 && per < 80) {
            System.out.println("Student is passed with B Grade");
        } else if (per >= 55 && per < 70) {
            System.out.println("Student is passed with C Grade");
        } else if (per >= 35 && per < 55) {
            System.out.println("Student is passed with D Grade");
        } else {
            System.out.println("Fail");
        }

    }

}

public class Student_Details {
    public static void main(String[] args) {

        // int Max = 0;
        // int Min = 0;

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n numbers: ");
        int n = sc.nextInt();

        Student[] students = new Student[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Enter Name of Student: ");
            String name = sc.next();
            System.out.println("Enter 1st Subject Marks: ");
            int m1 = sc.nextInt();
            System.out.println("Enter 2nd Subject Marks: ");
            int m2 = sc.nextInt();
            System.out.println("Enter 3rd Subject Marks: ");
            int m3 = sc.nextInt();
            System.out.println("Enter 4th Subject Marks: ");
            int m4 = sc.nextInt();
            System.out.println("Enter 5th Subject Marks: ");
            int m5 = sc.nextInt();

            students[i] = new Student(name, m1, m2, m3, m4, m5);
            students[i].calculatetotal();
            students[i].calculateper();
            students[i].calculategrade();

        }

        // Student s1 = new Student(55,98,76,98,99);
        // s1.calculatetotal();
        // s1.calculateper();
        // s1.calculategrade();

        // Student s2 = new Student(54,69,32,58,75);
        // s2.calculatetotal();
        // s2.calculateper();
        // s2.calculategrade();

    }

}
