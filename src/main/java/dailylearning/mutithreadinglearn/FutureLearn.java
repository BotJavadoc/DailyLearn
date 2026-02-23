package dailylearning.mutithreadinglearn;

import java.util.concurrent.*;

class ThreadingSample {
    public void threadOne() throws ExecutionException, InterruptedException {
        ExecutorService executorService = Executors.newFixedThreadPool(2);
        Future<String> future = executorService.submit(()-> {
           System.out.println("Starting future object inside executor");
           Thread.sleep(3000);
           System.out.println("After 3 seconds of wait time");
           return "hello";
        });
        System.out.println("checking future is running or not: "+future.isDone());
       // future.cancel(true);
        System.out.println("checking future is running or not: "+future.isDone());
        System.out.println(future.get());
        //System.out.println(future.cancel(true));
        executorService.shutdown();
    }
}

public class FutureLearn {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
    ThreadingSample threadingSample = new ThreadingSample();
    threadingSample.threadOne();
    }

}
