public class Main {

    private static final int MAX = 1_000_000_000; // Sum from 1 to 1,000,000
    private static final int NUM_THREADS = 4; // Number of threads for multi-threaded version

    // Single-threaded sum: Adds numbers from 1 to MAX in one thread
    public static long singleThreadSum() {
        long sum = 0;
        for (int i = 1; i <= MAX; i++) {
            sum += i;
        }
        return sum;
    }

    // Multi-threaded sum: Splits the range across multiple threads
    public static long multiThreadSum() throws InterruptedException {
        long[] partialSums = new long[NUM_THREADS]; // Store each thread's sum
        Thread[] threads = new Thread[NUM_THREADS]; // Array of threads

        // Divide the range (1 to MAX) into equal parts for each thread
        int range = MAX / NUM_THREADS;

        // Create and start threads
        for (int i = 0; i < NUM_THREADS; i++) {
            final int threadIndex = i;
            final int start = i * range + 1; // Start of range for this thread
            final int end = (i == NUM_THREADS - 1) ? MAX : (i + 1) * range; // End of range

            threads[i] = new Thread(() -> {
                long localSum = 0;
                // Sum numbers in this thread's range
                for (int j = start; j <= end; j++) {
                    localSum += j;
                }
                partialSums[threadIndex] = localSum; // Store result
            });
            threads[i].start(); // Start the thread
        }

        // Wait for all threads to finish
        for (Thread thread : threads) {
            thread.join();
        }

        // Combine results from all threads
        long totalSum = 0;
        for (long sum : partialSums) {
            totalSum += sum;
        }
        return totalSum;
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("Summing numbers from 1 to " + MAX);

        // Single-threaded sum
        long startTime = System.currentTimeMillis();
        long singleSum = singleThreadSum();
        long singleTime = System.currentTimeMillis() - startTime;
        System.out.println("Single-threaded sum: " + singleSum);
        System.out.println("Time taken (single-threaded): " + singleTime + " ms");

        // Multi-threaded sum
        startTime = System.currentTimeMillis();
        long multiSum = multiThreadSum();
        long multiTime = System.currentTimeMillis() - startTime;
        System.out.println("Multi-threaded sum: " + multiSum);
        System.out.println("Time taken (multi-threaded): " + multiTime + " ms");
    }
}