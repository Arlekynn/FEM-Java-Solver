package pl.mamcarz.fem.engine;

import org.ejml.simple.SimpleMatrix;

public class EjmlSolver implements EquationSolver {

    @Override
    public double[] solve(double[][] A, double[] b) {
        // Konwersja czystych tablic Javy na obiekty biblioteki EJML
        SimpleMatrix matrixA = new SimpleMatrix(A);
        SimpleMatrix vectorB = new SimpleMatrix(b.length, 1, true, b);

        // Wywołanie zewnętrznej biblioteki
        SimpleMatrix result = matrixA.solve(vectorB);

        // Konwersja wyniku z powrotem na czystą tablicę Javy
        double[] x = new double[b.length];
        for (int i = 0; i < b.length; i++) {
            x[i] = result.get(i, 0);
        }
        return x;
    }
}