public class Main {

    public static void main(String[] args) throws Exception {

        // -------------------------------
        // PART 1: Race Condition (No Sync)
        // -------------------------------
        System.out.println("=== Race Condition Demo ===");

        Counter counter1 = new Counter();

        Runnable task1 = () -> {
            for (int i = 0; i < 1000; i++) {
                counter1.value++;   // NOT synchronized
            }
        };

        Thread t1 = new Thread(task1);
        Thread t2 = new Thread(task1);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final Counter (No Sync): " + counter1.value);


        // -------------------------------
        // PART 2: Fixed with synchronized
        // -------------------------------
        System.out.println("\n=== Synchronized Fix ===");

        Counter counter2 = new Counter();

        Runnable task2 = () -> {
            for (int i = 0; i < 1000; i++) {
                counter2.increment();  // synchronized method
            }
        };

        Thread t3 = new Thread(task2);
        Thread t4 = new Thread(task2);

        t3.start();
        t4.start();

        t3.join();
        t4.join();

        System.out.println("Final Counter (Sync): " + counter2.value);


        // -------------------------------
        // PART 3: 5 Threads Test
        // -------------------------------
        System.out.println("\n=== 5 Threads Test ===");

        Counter counter3 = new Counter();

        Runnable task3 = () -> {
            for (int i = 0; i < 1000; i++) {
                counter3.increment();
            }
        };

        Thread[] threads = new Thread[5];

        for (int i = 0; i < 5; i++) {
            threads[i] = new Thread(task3);
            threads[i].start();
        }

        for (int i = 0; i < 5; i++) {
            threads[i].join();
        }

        System.out.println("Final Counter (5 Threads): " + counter3.value);


        // -------------------------------
        // PART 4: Sleep Demo (Parallelism)
        // -------------------------------
        System.out.println("\n=== Thread Interleaving Demo ===");

        Runnable task4 = () -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println(Thread.currentThread().getName() + " : " + i);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                }
            }
        };

        Thread t5 = new Thread(task4);
        Thread t6 = new Thread(task4);

        t5.start();
        t6.start();

        t5.join();
        t6.join();
    }
}