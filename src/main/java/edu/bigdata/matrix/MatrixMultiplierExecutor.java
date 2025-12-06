package edu.bigdata.matrix;

import java.util.concurrent.*;

public class MatrixMultiplierExecutor {

    public static double[][] multiply(double[][] A, double[][] B, int threads) throws InterruptedException {
        int n = A.length;
        int m = A[0].length;
        int p = B[0].length;

        double[][] C = new double[n][p];

        ExecutorService executor = Executors.newFixedThreadPool(threads);

        int rowsPerTask = (int) Math.ceil(n * 1.0 / threads);

        for (int t = 0; t < threads; t++) {
            int start = t * rowsPerTask;
            int end = Math.min(start + rowsPerTask, n);

            executor.submit(() -> {
                for (int i = start; i < end; i++) {
                    for (int k = 0; k < m; k++) {
                        double a_ik = A[i][k];
                        for (int j = 0; j < p; j++) {
                            C[i][j] += a_ik * B[k][j];
                        }
                    }
                }
            });
        }

        executor.shutdown();
        executor.awaitTermination(Long.MAX_VALUE, TimeUnit.NANOSECONDS);

        return C;
    }
}
