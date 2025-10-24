package Multithreading;

public class Example_1 {
public static void main(String[] args) {
    Thread_divby8 t1 = new Thread_divby8();
    t1.start();
    Even_number e = new Even_number();
    e.start();
}
}

class Thread_divby8 extends Thread {
    @Override
    public void run() {
        for (int i = 1; i < 100; i++) {
            if (i % 8 == 0) {
                System.out.printf("\n No is: %d", i);
            }
        }
        System.out.println();
    }
}

class Even_number extends Thread {
    @Override
    public void run() {
        for (int i = 51; i < 100; i++) {
            if (i % 2 == 0) {
                System.out.println("Even number is " + i);
            }

        }
    }
}




