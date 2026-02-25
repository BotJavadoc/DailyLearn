package dailylearning.mutithreadinglearn;

import java.util.concurrent.*;

public class BlockingQueueLearning {

    public static void main(String[] args) {

        BlockingQueue<Integer> queue =
                new ArrayBlockingQueue<>(5);

        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 10; i++) {
                    queue.put(i);
                    System.out.println("Produced: " + i);
                    Thread.sleep(500);
                }
            } catch (Exception e) {}
        });

        Thread consumer = new Thread(() -> {
            try {
                while (!queue.isEmpty()) {
                    Integer value = queue.take();
                    System.out.println("Consumed: " + value);
                    Thread.sleep(1000);
                }
            } catch (Exception e) {}
        });

        producer.start();
        consumer.start();
    }
}