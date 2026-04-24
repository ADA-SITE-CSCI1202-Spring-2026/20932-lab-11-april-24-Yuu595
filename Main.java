public class Main {

    static class MathTask implements Runnable {
        int id;

        MathTask(int id) {
            this.id = id;
        }

        public void run() {
            long sum = 0;

            for (int i = 0; i < 10000000; i++) {
                sum += i * i * i + i * id;
            }

            System.out.println("Thread " + id + " finished");
        }
    }

    public static void main(String[] args) throws Exception {

        int cores = Runtime.getRuntime().availableProcessors();
        System.out.println("Cores: " + cores);

        long start1 = System.currentTimeMillis();

        Thread t1 = new Thread(new MathTask(1));
        t1.start();
        t1.join();

        long end1 = System.currentTimeMillis();
        System.out.println("1 thread time: " + (end1 - start1) + " ms");

        Thread[] threads = new Thread[cores];

        long start2 = System.currentTimeMillis();

        for (int i = 0; i < cores; i++) {
            threads[i] = new Thread(new MathTask(i));
            threads[i].start();
        }

        for (int i = 0; i < cores; i++) {
            threads[i].join();
        }

        long end2 = System.currentTimeMillis();
        System.out.println("Max threads time: " + (end2 - start2) + " ms");
    }
}