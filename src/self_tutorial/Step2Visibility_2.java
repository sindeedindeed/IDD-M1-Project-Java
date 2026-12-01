package self_tutorial;

public class Step2Visibility_2 {
    private static volatile boolean stop = false;

    public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(() -> {
           long count = 0;
           while(!stop) {
               count++;
           }
           System.out.println("Count is: " + count);
        });

        worker.start();

        Thread.sleep(1000);
        System.out.println("Main setting stop: True...");
        stop = true;
    }
}