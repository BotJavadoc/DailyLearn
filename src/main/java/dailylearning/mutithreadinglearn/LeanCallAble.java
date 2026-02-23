package dailylearning.mutithreadinglearn;

import java.util.List;
import java.util.concurrent.*;

class CreateThread {
    public void threadOne() throws ExecutionException, InterruptedException {
        long start = System.currentTimeMillis();
        ExecutorService executorService = Executors.newFixedThreadPool(3);
        Callable<String> callable = () -> {
            Thread.sleep(3000);
          return "hello";
        };
        Future<String> future = executorService.submit(callable);
        executorService.submit(callable);
        executorService.submit(callable);
        System.out.println(future.get());
        long end = System.currentTimeMillis();
        System.out.println("Total Time: " + (end - start) + " ms");
        executorService.shutdown();
    }
    public void callingMultipleThreads() throws InterruptedException, ExecutionException {
        long start = System.currentTimeMillis();
        ExecutorService executorService = Executors.newFixedThreadPool(10);
        List<Callable<Integer>> multiple = List.of(
                ()-> {
                Thread.sleep(3000);
                    return 10+20;
                },
                ()-> {
                    Thread.sleep(3000);
                    return 20+30;
                },
                ()-> {
                    Thread.sleep(3000);
                    return  30+50;
                }
        );
        List<Future<Integer>> callFuture = executorService.invokeAll(multiple);
        for(Future<Integer> f : callFuture) {
            System.out.println(f.get());
        }
        long end = System.currentTimeMillis();
        System.out.println("Total Time: " + (end - start) + " ms");
        executorService.shutdown();
    }
}


public class LeanCallAble {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        CreateThread createThread = new CreateThread();
        createThread.threadOne();
        createThread.callingMultipleThreads();
    }
}
