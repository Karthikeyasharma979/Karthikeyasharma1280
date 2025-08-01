import java.io.FileReader;
import java.math.BigInteger;
import java.util.*;
import org.json.simple.*;
import org.json.simple.parser.*;

public class Main {
    public static void main(String[] args) {
        try {
            Object obj = new JSONParser().parse(new FileReader("input.json"));
            JSONObject jsonObject = (JSONObject) obj;

            JSONObject keys = (JSONObject) jsonObject.get("keys");
            long k = (Long) keys.get("k");

            List<BigInteger> xValues = new ArrayList<>();
            List<BigInteger> yValues = new ArrayList<>();

            for (Object keyObj : jsonObject.keySet()) {
                String key = keyObj.toString();
                if (key.equals("keys")) continue;

                JSONObject root = (JSONObject) jsonObject.get(key);
                BigInteger x = new BigInteger(key);
                int base = Integer.parseInt((String) root.get("base"));
                String encoded = (String) root.get("value");

                BigInteger y = new BigInteger(encoded, base);
                xValues.add(x);
                yValues.add(y);
            }

            BigInteger[] coefficients = PolynomialSolver.solvePolynomial(xValues, yValues, (int) k);
            //System.out.println("Polynomial Coefficients:");
            for (int i = 0; i < coefficients.length; i++) {
                //System.out.println("a" + i + " = " + coefficients[i]);
            }
            System.out.println("Secret (c) = " + coefficients[0]);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
