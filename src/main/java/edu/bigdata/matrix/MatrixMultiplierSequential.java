package edu.bigdata.matrix;

public class MatrixMultiplierSequential {

    public static double[][] multiply(double[][] A, double[][] B) {
        int n = A.length;
        int m = A[0].length;
        int p = B[0].length;

        double[][] C = new double[n][p];

        for (int i = 0; i < n; i++) {
            for (int k = 0; k < m; k++) {
                double a_ik = A[i][k];
                for (int j = 0; j < p; j++) {
                    C[i][j] += a_ik * B[k][j];
                }
            }
        }
        return C;
    }
}
