import java.util.concurrent.Semaphore;

public class DiningPhilosophersFixed {
    private static final int COUNT = 5;
    private static final Semaphore[] forks = new Semaphore[COUNT];

    static class Philosopher extends Thread {
        private final int id;
        private final int firstFork;
        private final int secondFork;

        Philosopher(int id) {
            this.id = id;
            int left = id;
            int right = (id + 1) % COUNT;

            if (id == COUNT - 1) {
                this.firstFork = right;
                this.secondFork = left;
            } else {
                this.firstFork = left;
                this.secondFork = right;
            }
        }

        @Override
        public void run() {
            try {
                for (int i = 1; i <= 10; i++) {
                    System.out.println("Philosopher " + (id + 1) + " думає, ітерація " + i);

                    forks[firstFork].acquire();
                    System.out.println("Philosopher " + (id + 1) + " взяв виделку " + (firstFork + 1));

                    forks[secondFork].acquire();
                    System.out.println("Philosopher " + (id + 1) + " взяв виделку " + (secondFork + 1));

                    System.out.println("Philosopher " + (id + 1) + " їсть, ітерація " + i);

                    forks[secondFork].release();
                    forks[firstFork].release();

                    System.out.println("Philosopher " + (id + 1) + " поклав обидві виделки");
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        for (int i = 0; i < COUNT; i++) {
            forks[i] = new Semaphore(1);
        }

        Philosopher[] philosophers = new Philosopher[COUNT];
        for (int i = 0; i < COUNT; i++) {
            philosophers[i] = new Philosopher(i);
            philosophers[i].start();
        }

        for (Philosopher philosopher : philosophers) {
            philosopher.join();
        }

        System.out.println("Simulation completed without deadlock.");
    }
}