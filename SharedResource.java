public class SharedResource {

    private int value;
    private boolean bChanged = false;

    public synchronized void set(int value) {
        try {
            while (bChanged) {
                wait();
            }

            this.value = value;
            System.out.println("Produced: " + value);

            bChanged = true;
            notify();

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public synchronized int get() {
        try {
            while (!bChanged) {
                wait();
            }

            System.out.println("Consumed: " + value);

            bChanged = false;
            notify();

        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        return value;
    }
}