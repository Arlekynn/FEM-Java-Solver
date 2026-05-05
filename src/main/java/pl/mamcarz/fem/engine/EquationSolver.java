package pl.mamcarz.fem.engine;

public interface EquationSolver {
    /**
     * Rozwiązuje układ równań liniowych: A * x = b
     * @param A Macierz główna układu
     * @param b Wektor wyrazów wolnych
     * @return Wektor x (rozwiązanie)
     */
    double[] solve(double[][] A, double[] b);
}