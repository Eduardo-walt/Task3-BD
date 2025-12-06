package edu.bigdata.matrix;

import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class MatrixMultiplierAtomic {

    public static double[][] multiply(double[][] A, double[][] B, int threads) throws InterruptedException {
        int n = A.length;
        int m = A[0].length;
        int p = B[0].length;

        double[][] C = new double[n][p];

        AtomicInteger row = new AtomicInteger(0);
        ExecutorService executor = Executors.newFixedThreadPool(threads);

        Runnable worker = () -> {
            int i;
            while ((i = row.getAndIncrement()) < n) {
                for (int k = 0; k < m; k++) {
                    double a_ik = A[i][k];
                    for (int j = 0; j < p; j++) {
                        C[i][j] += a_ik * B[k][j];
                    }
                }
            }
        };

        for (int t = 0; t < threads; t++) {
            executor.submit(worker);
        }

        executor.shutdown();
        executor.awaitTermination(Long.MAX_VALUE, TimeUnit.NANOSECONDS);

        return C;
    }
}
