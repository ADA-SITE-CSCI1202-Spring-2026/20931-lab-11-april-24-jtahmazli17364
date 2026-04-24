public class DynamicScalingMain {

    private static final int TOTAL_WORK = 10_000_000;

    public static void main(String[] args) throws InterruptedException {

        int cores = Runtime.getRuntime().availableProcessors();
        System.out.println("Available cores: " + cores);

        // 🔹 Test with 1 thread
        long start1 = System.currentTimeMillis();

        Thread singleThread = new Thread(new MathTask(0, TOTAL_WORK));
        singleThread.start();
        singleThread.join();

        long end1 = System.currentTimeMillis();
        System.out.println("Time with 1 thread: " + (end1 - start1) + " ms");

        // 🔹 Test with max threads
        long start2 = System.currentTimeMillis();

        Thread[] threads = new Thread[cores];
        int chunk = TOTAL_WORK / cores;

        for (int i = 0; i < cores; i++) {
            int start = i * chunk;
            int end = (i == cores - 1) ? TOTAL_WORK : start + chunk;

            threads[i] = new Thread(new MathTask(start, end), "Thread-" + i);
            threads[i].start();
        }

        // 🔹 Wait for all threads
        for (Thread t : threads) {
            t.join();
        }

        long end2 = System.currentTimeMillis();
        System.out.println("Time with " + cores + " threads: " + (end2 - start2) + " ms");
    }
}