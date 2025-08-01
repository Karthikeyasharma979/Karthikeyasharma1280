import java.math.BigInteger;
import java.util.*;

public class PolynomialSolver {
    public static BigInteger[] solvePolynomial(List<BigInteger> xValues, List<BigInteger> yValues, int k) {
        BigInteger[][] A = new BigInteger[k][k];
        BigInteger[] b = new BigInteger[k];

        for (int i = 0; i < k; i++) {
            BigInteger x = xValues.get(i);
            BigInteger y = yValues.get(i);
            b[i] = y;
            BigInteger term = BigInteger.ONE;
            for (int j = 0; j < k; j++) {
                A[i][j] = term;
                term = term.multiply(x);
            }
        }

        return MatrixUtil.solveLinearSystem(A, b);
    }
}
