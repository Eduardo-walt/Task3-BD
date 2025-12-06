package edu.bigdata.matrix;

import java.util.Random;

public class MatrixGenerator {

    private static final Random rand = new Random();

    public static double[][] randomMatrix(int n, int m) {
        double[][] A = new double[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                A[i][j] = rand.nextDouble();
            }
        }
        return A;
    }
}
