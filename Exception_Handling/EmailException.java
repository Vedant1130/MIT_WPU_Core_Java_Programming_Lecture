package Exception_Handling;

import java.util.Scanner;

class EmailException {
    public static void main(String[] args) {
        try {
            acceptemail();
        } catch (emailexc e) {
            e.printStackTrace();
        }
    }

    static void acceptemail() throws emailexc {
        String email;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your Email:");
        email = sc.next();
        if (Character.isDigit(email.charAt(0))) {
            throw new emailexc("Email cannot Start with digit.");
        } else {
            if (email.contains("@")) {
                System.out.println(email);
            } else {
                throw new emailexc("Email should contain @ symbol.");
            }
        }
    }

}

class emailexc extends Exception {
    emailexc(String s) {
        super(s);
    }
}