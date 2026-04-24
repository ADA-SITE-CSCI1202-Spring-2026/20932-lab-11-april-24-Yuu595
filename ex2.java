class SharedResource {
    private int value;
    private boolean bChanged = false;

    public synchronized void set(int value) {
        this.value = value;
        bChanged = true;
        notify();
    }

    public synchronized int get() {
        while (!bChanged) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        bChanged = false;
        return value;
    }
}

class Producer extends Thread {
    SharedResource resource;

    Producer(SharedResource resource) {
        this.resource = resource;
    }

    public void run() {
        resource.set(100);
        System.out.println("Produced: 100");
    }
}

class Consumer extends Thread {
    SharedResource resource;

    Consumer(SharedResource resource) {
        this.resource = resource;
    }

    public void run() {
        int data = resource.get();
        System.out.println("Consumed: " + data);
    }
}

public class ex2 {
    public static void main(String[] args) {
        SharedResource resource = new SharedResource();

        Producer p = new Producer(resource);
        Consumer c = new Consumer(resource);

        c.start();
        p.start();
    }
}