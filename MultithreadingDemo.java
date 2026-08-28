import java.util.LinkedList;
import java.util.Queue;

class MessageBuffer {
    private final Queue<String> queue = new LinkedList<>();
    private final int capacity;

    public MessageBuffer(int capacity) {
        this.capacity = capacity;
    }

    // Producer calls this to add data
    public synchronized void produce(String message) throws InterruptedException {
        // Wait if the queue is full
        while (queue.size() == capacity) {
            System.out.println("Buffer is FULL. Producer is waiting...");
            wait(); // Releases the lock and pauses the producer thread
        }

        queue.add(message);
        System.out.println("PRODUCED: " + message);

        // Notify the consumer that there is new data available
        notify();
    }

    // Consumer calls this to take data
    public synchronized String consume() throws InterruptedException {
        // Wait if the queue is empty
        while (queue.isEmpty()) {
            System.out.println("Buffer is EMPTY. Consumer is waiting...");
            wait(); // Releases the lock and pauses the consumer thread
        }

        String message = queue.poll();
        System.out.println("CONSUMED: " + message);

        // Notify the producer that space is now available
        notify();

        return message;
    }
}

public class MultithreadingDemo {
    public static void main(String[] args) {
        MessageBuffer buffer = new MessageBuffer(4); // Max capacity of 2 items

        // Thread 1: Producer
        Thread producerThread = new Thread(() -> {
            try {
                for (int i = 1; i <= 8; i++) {
                    buffer.produce("Task #" + i);
                    Thread.sleep(200); // Simulate time taken to generate data
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        // Thread 2: Consumer
        Thread consumerThread = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    buffer.consume();
                    Thread.sleep(1200); // Simulate time taken to process data (slower than producer)
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        // Start both threads concurrently
        producerThread.start();
        consumerThread.start();
    }
}