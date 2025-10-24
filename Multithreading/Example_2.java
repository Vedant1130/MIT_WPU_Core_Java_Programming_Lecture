package Multithreading;

public class Example_2 {
    public static void main(String[] args) {
        AlphabetThread at = new AlphabetThread();
        at.start();
        Fibonacci F = new Fibonacci();
        F.start();
    }

}

class Fibonacci extends Thread {
    int n1 = 0, n2 = 1, n3;

    @Override
    public void run() {
        for (int i = 3; i <= 13; i++) {
            n3 = n2 + n1;
            System.out.println(n3);
            n1 = n2;
            n2 = n3;
        }
    }
}

class AlphabetThread extends Thread {
    public void run() {
        for (int j = 1; j <= 5; j++) {
            System.out.print("Alphabets Set " + j + ": ");
            for (char ch = 'A'; ch <= 'Z'; ch++) {
                System.out.print(ch + " ");
            }
        }
    }
}

