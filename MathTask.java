public class MathTask implements Runnable {
    private final int start;
    private final int end;

    public MathTask(int start, int end) {
        this.start = start;
        this.end = end;
    }

    @Override
    public void run() {
        long sum = 0;
        for (int i = start; i < end; i++) {
            for (int j = 1; j <= 10; j++) {
                sum += (long) i * i * i + (long) i * j;
            }
        }
        // Optional: print to avoid optimization removal
        System.out.println(Thread.currentThread().getName() + " sum = " + sum);
    }
}