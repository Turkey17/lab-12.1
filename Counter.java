class Counter {
    int value = 0;

    // Synchronized method (used in fixed version)
    synchronized void increment() {
        value++;
    }
}