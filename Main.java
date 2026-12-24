public class Main {
    static final int COUNT = 1_000_000;
    static int counter = 0;

    static synchronized void add() {
        counter++;
    }

    public static void main(String[] args) throws InterruptedException {
        Runnable task = () -> {
            for (int i = 0; i < COUNT; i++) {
                add();
            }
        };
        Thread first = new Thread(task);
        Thread second = new Thread(task);

        long start = System.currentTimeMillis();
        first.start();
        second.start();
        // ждём оба потока, потом смотрим итог
        first.join();
        second.join();
        int expected = COUNT + COUNT;
        System.out.println("ожидалось: " + expected);
        System.out.println("получилось: " + counter);
        System.out.println("потеряно: " + (expected - counter));
        System.out.println("время: " + (System.currentTimeMillis() - start) + " мс");
    }
}
