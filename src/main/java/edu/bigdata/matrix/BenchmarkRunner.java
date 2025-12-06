package edu.bigdata.matrix;

public class BenchmarkRunner {

    public static void main(String[] args) throws Exception {

        int n = args.length > 0 ? Integer.parseInt(args[0]) : 800;
        int threads = args.length > 1 ? Integer.parseInt(args[1]) : Runtime.getRuntime().availableProcessors();


        System.out.println("==== MATRIX MULTIPLICATION BENCHMARK ====");
        System.out.println("Matrix size: " + n + "x" + n);
        System.out.println("Threads: " + threads);

        double[][] A = MatrixGenerator.randomMatrix(n, n);
        double[][] B = MatrixGenerator.randomMatrix(n, n);

        // 1) Secuencial
        long t0 = System.nanoTime();
        double[][] Cseq = MatrixMultiplierSequential.multiply(A, B);
        long t1 = System.nanoTime();
        double seqTime = (t1 - t0) / 1e6;

        System.out.println("Sequential: " + seqTime + " ms");

        // 2) Executor
        t0 = System.nanoTime();
        double[][] Cexec = MatrixMultiplierExecutor.multiply(A, B, threads);
        t1 = System.nanoTime();
        double execTime = (t1 - t0) / 1e6;

        System.out.println("Executor: " + execTime + " ms");

        // 3) Streams
        t0 = System.nanoTime();
        double[][] Cstreams = MatrixMultiplierStreams.multiply(A, B);
        t1 = System.nanoTime();
        double streamTime = (t1 - t0) / 1e6;

        System.out.println("Streams: " + streamTime + " ms");

        // 4) AtomicInteger
        t0 = System.nanoTime();
        double[][] Catomic = MatrixMultiplierAtomic.multiply(A, B, threads);
        t1 = System.nanoTime();
        double atomicTime = (t1 - t0) / 1e6;

        System.out.println("Atomic: " + atomicTime + " ms");

        // Speedups
        System.out.println("\n--- SPEEDUP ---");
        System.out.println("Executor speedup: " + seqTime / execTime);
        System.out.println("Streams speedup: " + seqTime / streamTime);
        System.out.println("Atomic speedup: " + seqTime / atomicTime);
    }
}
