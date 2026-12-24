public class Main {
    static int counter = 0;
    static synchronized void add() {
        counter++;
    }

    static class MyThread extends Thread {
        public void run() {
            for (int i = 0; i < 1000000; i++) {
                add();
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();
        long start = System.currentTimeMillis();
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("ожидалось: 2000000");
        System.out.println("получилось: " + counter);
        System.out.println("потеряно: " + (2000000 - counter));
        System.out.println("время: " + (System.currentTimeMillis() - start) + " мс");
    }
}
