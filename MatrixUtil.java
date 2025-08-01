import java.math.BigInteger;

public class MatrixUtil {
    public static BigInteger[] solveLinearSystem(BigInteger[][] A, BigInteger[] b) {
        int n = A.length;
        BigInteger[] x = new BigInteger[n];

        for (int i = 0; i < n; i++) {
            // Partial pivot
            int max = i;
            for (int j = i + 1; j < n; j++) {
                if (A[j][i].abs().compareTo(A[max][i].abs()) > 0) {
                    max = j;
                }
            }

            // Swap rows in A and b
            BigInteger[] tempRow = A[i];
            A[i] = A[max];
            A[max] = tempRow;

            BigInteger tempVal = b[i];
            b[i] = b[max];
            b[max] = tempVal;

            // Elimination
            for (int j = i + 1; j < n; j++) {
                if (!A[i][i].equals(BigInteger.ZERO)) {
                    BigInteger factor = A[j][i].divide(A[i][i]);
                    for (int k = i; k < n; k++) {
                        A[j][k] = A[j][k].subtract(factor.multiply(A[i][k]));
                    }
                    b[j] = b[j].subtract(factor.multiply(b[i]));
                }
            }
        }

        // Back-substitution
        for (int i = n - 1; i >= 0; i--) {
            BigInteger sum = b[i];
            for (int j = i + 1; j < n; j++) {
                sum = sum.subtract(A[i][j].multiply(x[j]));
            }
            x[i] = A[i][i].equals(BigInteger.ZERO) ? BigInteger.ZERO : sum.divide(A[i][i]);
        }

        return x;
    }
}
