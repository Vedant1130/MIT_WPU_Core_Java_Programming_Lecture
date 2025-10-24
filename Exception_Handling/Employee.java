// Write a program to calculate the salary of employee while calculating salary take a basic_salary from user if Basic_Salary < 3000.
// Program will throw a exception PayOutofBoundException.
// da = 17% of Basic_Salary.
// va = 7% of Basic_Salary.
// HRA = 25% of Basic_Salary.
// PF = 5% of Gross_Salary.
// lic = 8% of Basic_Salary.
// TDS = 10% of Gross_Salary.

package Exception_Handling;

import java.util.Scanner;

public class Employee {
    String name;
    int Basic_Salary;
    int da, hra, va, pf, lic, gross, net_sal, tds;

    Employee(String n, int b) {
        name = n;
        Basic_Salary = b;
    }

    double Calculate_Salary() throws PayOutofBoundException {
        if (Basic_Salary < 3000) {
            throw new PayOutofBoundException(Basic_Salary);
        }
        da = Basic_Salary * 17 / 100;
        va = Basic_Salary * 7 / 100;
        hra = Basic_Salary * 25 / 100;
        gross = Basic_Salary + hra + da + va;
        pf = gross * 5 / 100;
        lic = Basic_Salary * 8 / 100;
        tds = gross * 10 / 100;
        net_sal = gross - (pf + lic + tds);
        // System.out.println("Gross Salary: "+ gross);
        return net_sal;
    }

    // String Check_Name(){
    //     if(name.charAt(0) || name)
    // }

    void display() {
        System.out.println("---Employee Details---");
        System.out.println("Name of Employee :: " + name);
        System.out.println("Basic Salary of Employee: " + Basic_Salary);
        System.out.println("Da of Employee: "  + da );
        System.out.println("Va of Employee: " + va);
        System.out.println("HRA of Employee: " + hra);
        System.out.println("Gross_Salary of Employee: " + gross);
        System.out.println("PF of Employee: " + pf);
        System.out.println("LIC of Employee: " + lic);
        System.out.println("TDS of Employee: " + tds);
        System.out.println("Net_Salary of Employee: " + net_sal);
    }
    public static void main(String[] args) {
        try{
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter number of employees: ");
            int n = sc.nextInt();
            Employee[] emp = new Employee[n];
            
            for(int i = 0; i < n; i++) {
                System.out.print("Enter name: ");
                String name = sc.next();
                System.out.print("Enter salary: ");
                int salary = sc.nextInt();
                emp[i] = new Employee(name, salary);
                double netSal = emp[i].Calculate_Salary();
                emp[i].display();
            }
        }
        catch(PayOutofBoundException e1){
            System.out.println("salary must be greater than 3000: "+e1);
        }
    }
}

class PayOutofBoundException extends Exception {
    PayOutofBoundException(int Basic_Salary) {
        super("Salary is less than 3000: " + Basic_Salary);
    }
}

