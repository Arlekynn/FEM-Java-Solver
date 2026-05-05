package pl.mamcarz.fem.math;

import pl.mamcarz.fem.model.GlobalData;

public class MatrixHCalculator {

    private MatrixHCalculator(){
        throw new IllegalStateException("Utility Class!");
    }

    public static double[][] calculateMatrixH(UniversalElement univElem, GlobalData data, double[] determinant, double[][] jacobianInverses){
        int nNodes = univElem.dN_dXi[0].length; // Dynamiczny odczyt
        double[][] HMatrix = new double[nNodes][nNodes];
        int numPoints = univElem.integrationPoints.length;
        double k = data.k();

        for (int p = 0; p < numPoints; p++) {
            double detJ = determinant[p];
            double weight = univElem.integrationPoints[p].weight();

            double invJ11 = jacobianInverses[p][0];
            double invJ12 = jacobianInverses[p][1];
            double invJ21 = jacobianInverses[p][2];
            double invJ22 = jacobianInverses[p][3];

            // Macierz B musi pomieścić wszystkie węzły
            double[][] B = new double[2][nNodes];

            for (int i = 0; i < nNodes; i++) {
                double dN_dXi = univElem.dN_dXi[p][i];
                double dN_dEta = univElem.dN_dEta[p][i];

                B[0][i] = invJ11 * dN_dXi + invJ12 * dN_dEta;
                B[1][i] = invJ21 * dN_dXi + invJ22 * dN_dEta;
            }

            for (int i = 0; i < nNodes; i++) {
                for (int j = 0; j < nNodes; j++) {
                    double bTb = (B[0][i] * B[0][j]) + (B[1][i] * B[1][j]);
                    HMatrix[i][j] += bTb * k * detJ * weight;
                }
            }
        }
        return HMatrix;
    }
}
