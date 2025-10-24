import Student.StudentPer;
import Student.StudentInfo;
import java.util.Scanner;

public class Stud {
    public static void main(String[] args) {

        int rn, m1, m2, m3;
        String name, cls;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Roll No: ");
        rn = sc.nextInt();
        System.out.println("Enter Name: ");
        name = sc.next();
        System.out.println("Enter Class: ");
        cls = sc.next();
        System.out.println("Enter marks of Java: ");
        m1 = sc.nextInt();
        System.out.println("Enter marks of DBMS: ");
        m2 = sc.nextInt();
        System.out.println("Enter marks of Python: ");
        m3 = sc.nextInt();

        StudentPer p = new StudentPer();
        double per;
        per = p.cal(m1, m2, m3);

        StudentInfo s = new StudentInfo();
        s.display(rn, name, cls, per);
        sc.close();

    }

}