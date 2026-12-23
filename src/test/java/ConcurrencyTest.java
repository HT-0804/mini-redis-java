import com.miniredis.storage.InMemoryStore;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;


public class ConcurrencyTest {
    public static void main(String[] args) throws InterruptedException {
        AtomicInteger putCount = new AtomicInteger();
        AtomicInteger ttlPutCount = new AtomicInteger();
        AtomicInteger getCount = new AtomicInteger();
        AtomicInteger delCount = new AtomicInteger();
        AtomicInteger keysCount = new AtomicInteger();
        int maxEntries = 50;
        int threadNumbers = 10;
        int operations = 1_000;
        List<Throwable> errors = new CopyOnWriteArrayList<>();

        CountDownLatch startGate = new CountDownLatch(1);

        try (InMemoryStore<String, String> store = new InMemoryStore<>(maxEntries);
             ExecutorService pool = Executors.newFixedThreadPool(threadNumbers)) {
            for (int i = 0; i < threadNumbers; i++) {
                pool.submit(() -> {
                    Random random = new Random();
                    try {
                        startGate.await();
                        for (int j = 0; j < operations; j++) {
                            String key = "key-" + random.nextInt(maxEntries * 2 );
                            int op = random.nextInt(5);
                            switch (op) {
                                case 0 -> {
                                    store.put(key, "val-" + j); putCount.incrementAndGet();
                                }
                                case 1 -> {
                                    store.put(key, "ttl-val-" + j, 50+ random.nextInt(150)); ttlPutCount.incrementAndGet();
                                }
                                case 2 -> {
                                    store.get(key);getCount.incrementAndGet();
                                }
                                case 3 -> {
                                    store.delete(key);delCount.incrementAndGet();
                                }
                                case 4 -> {
                                    store.keys();keysCount.incrementAndGet();
                                }
                            }
                            if (j < 10) {
                                System.out.printf("[%s] op=%d key=%s%n",
                                        Thread.currentThread().getName(), op, key);
                            }
                        }
                    } catch (Throwable e) {
                        errors.add(e);
                    }
                });
            }
            long startNanos = System.nanoTime();
         startGate.countDown();
            pool.shutdown();

            boolean finished =  pool.awaitTermination(30, TimeUnit.SECONDS);
            long elapsedMs = (System.nanoTime() - startNanos) / 1_000_000;
            if(!finished) {
                throw new AssertionError("Pool did not terminate possible deadlocks");
            }
            if(!errors.isEmpty()) {
                errors.get(0).printStackTrace();
                throw new AssertionError(errors.get(0)+"Some other Exceptions"+errors.size());
            }
            int finalSize = store.keys().size();
            if(finalSize > maxEntries) {
                throw new AssertionError("LRU Cache Broken present capacity ->" +finalSize+" Max Size was->"+maxEntries);
            }
            store.put("temp-check","Hello",100L);
            Thread.sleep(250L);
            String expiredVal = store.get("temp-check");
            long ttlAfterExpiry = store.getRemainingTtlMillis("temp-check");
            if(expiredVal != null || ttlAfterExpiry != -2L) {
                throw new AssertionError("Ttl check Failed! get()= "+ expiredVal + " ttl- " + ttlAfterExpiry);
            }

            System.out.println("Passed: 10,000 concurrent ops with 0 errors");
            System.out.println("Final Store Size->"+finalSize+"(max"+maxEntries+")");
            int totalOps = putCount.get() + ttlPutCount.get() + getCount.get() + delCount.get() + keysCount.get();
            System.out.println("=== Concurrency Stress Test Summary ===");
            System.out.println("Time taken : " + elapsedMs + " ms (~" + (totalOps * 1000L / Math.max(1, elapsedMs)) + " ops/sec)");
            System.out.println("PUT        : " + putCount.get());
            System.out.println("PUT (TTL)  : " + ttlPutCount.get());
            System.out.println("GET        : " + getCount.get());
            System.out.println("DELETE     : " + delCount.get());
            System.out.println("KEYS       : " + keysCount.get());
            System.out.println("Total Ops  : " + totalOps);

        }
    }
}