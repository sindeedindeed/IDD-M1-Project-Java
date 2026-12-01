package self_tutorial;

public class Step1Test {
    public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Worker: " + i);
            }
        });

        worker.start();

        for (int i = 1; i <= 5; i++) {
            System.out.println("Main: " + i);
        }

        worker.join();
    }
}