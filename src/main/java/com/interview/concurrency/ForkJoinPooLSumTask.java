package com.interview.concurrency;

import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;

public class ForkJoinPooLSumTask extends RecursiveTask<Long> {

    private final long start,end;
    private static final int THRESHOLD = 10_000;


    public ForkJoinPooLSumTask( long start, long end) {
        this.start=start;
        this.end=end;
    }

    @Override
    protected Long compute() {
        if (end - start <= THRESHOLD) {
            // base case: small enough, do it directly
            long sum = 0;
            for (long i = start; i <= end; i++) sum += i;
            return sum;
        } else {
            // split into two subtasks
            long mid = (start + end) / 2;
            ForkJoinPooLSumTask left = new ForkJoinPooLSumTask(start, mid);
            ForkJoinPooLSumTask right = new ForkJoinPooLSumTask(mid + 1, end);

            left.fork(); // run left task asynchronously
            long rightResult = right.compute(); // compute right task in current thread
            long leftResult = left.join(); // wait for left task to finish

            return leftResult + rightResult; // combine results
        }
    }

    public static void main(String[] args) {

        ForkJoinPool pool = new ForkJoinPool();
        long result = pool.invoke(new ForkJoinPooLSumTask(0,1_000_000));
        System.out.println(result);
    }
}
