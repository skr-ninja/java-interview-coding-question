package Java68;

public class OrderProcessor implements Runnable {
    private volatile boolean isRunning = true;

    @Override
    public void run() {
        while (isRunning) {
            processOrder();
        }

        System.out.println("====Stopped====" + isRunning);
    }

    private void processOrder() {
        System.out.println("Processing order...");
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

    }

    public void shutdown() {
        isRunning = false;
    }

    public static void main(String[] args) {
        OrderProcessor orderProcessor = new OrderProcessor();
        Thread thread = new Thread(orderProcessor);
        thread.start();

        orderProcessor.shutdown();

    }

}
