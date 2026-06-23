package hardening_tests;

import com.netflix.zuul.message.Headers;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class Headers_Concurrency_Medium {
    public static void main(String[] args) throws InterruptedException {
        final Headers headers = new Headers();
        int numThreads = 20;
        int iterations = 2000;
        ExecutorService executor = Executors.newFixedThreadPool(numThreads);
        final AtomicInteger exceptionsCaught = new AtomicInteger(0);

        System.out.println("Starting concurrent modifications to Headers...");
        for (int i = 0; i < numThreads; i++) {
            final int threadId = i;
            executor.submit(() -> {
                try {
                    for (int j = 0; j < iterations; j++) {
                        headers.add("Test-Header-" + threadId + "-" + j, "value");
                        headers.getFirst("Test-Header-" + threadId + "-" + j);
                        if (j % 10 == 0 && j > 0) {
                            headers.remove("Test-Header-" + threadId + "-" + (j-10));
                        }
                    }
                } catch (Exception e) {
                    System.out.println("Caught exception: " + e);
                    exceptionsCaught.incrementAndGet();
                    e.printStackTrace();
                }
            });
        }

        executor.shutdown();
        executor.awaitTermination(30, TimeUnit.SECONDS);

        System.out.println("Exceptions caught: " + exceptionsCaught.get());
        int removesPerThread = (iterations - 1) / 10;
        int expectedSize = numThreads * iterations - numThreads * removesPerThread;
        System.out.println("Final headers size: " + headers.size() + " (Expected: " + expectedSize + ")");

        if (exceptionsCaught.get() == 0 && headers.size() == expectedSize) {
             System.out.println("SUCCESS: Concurrency handled correctly!");
        } else {
             System.out.println("FAILURE: Concurrency issues detected!");
        }
    }
}
