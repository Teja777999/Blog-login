import java.util.Scanner;

public class ProdCons {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("number of items to be produced and consumed: ");
        int n = scanner.nextInt();
        
        if (n <= 0) {
            System.out.println("Invalid input: Number of items must be positive.");
            scanner.close();
            return;
        }
        
        Product product = new Product();
        
        Producer producer = new Producer(product, n);
        Consumer consumer = new Consumer(product, n);
        
        Thread producerThread = new Thread(producer);
        Thread consumerThread = new Thread(consumer);
        
        producerThread.start();
        consumerThread.start();
        
        try {
            producerThread.join();
            consumerThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        scanner.close();
    }
}
