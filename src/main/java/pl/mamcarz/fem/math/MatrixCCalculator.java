package pl.mamcarz.fem.math;

import pl.mamcarz.fem.model.GlobalData;

public class MatrixCCalculator {

    private MatrixCCalculator() {
        throw new IllegalStateException("Utility class!");
    }

    public static double[][] calculateCMatrix(UniversalElement univElem, GlobalData data, double[] determinant) {
        int nNodes = univElem.N[0].length; // Dynamiczne pobranie liczby funkcji kształtu (czyli węzłów)
        double[][] CMatrix = new double[nNodes][nNodes];
        int numPoints = univElem.integrationPoints.length;

        double c = data.c();
        double rho = data.rho();

        for (int p = 0; p < numPoints; p++) {
            double detJ = determinant[p];
            double weight = univElem.integrationPoints[p].weight();

            // Pętle kręcą się do nNodes, a nie do 4
            for (int i = 0; i < nNodes; i++) {
                for (int j = 0; j < nNodes; j++) {
                    double Ni_Nj = univElem.N[p][i] * univElem.N[p][j];
                    CMatrix[i][j] += Ni_Nj * c * rho * detJ * weight;
                }
            }
        }
        return CMatrix;
    }
}