package pl.mamcarz.fem.math;

import pl.mamcarz.fem.model.Node;

public class JacobianCalculator {

    private JacobianCalculator() {
        throw new IllegalStateException("Utility class!");
    }

    public static double[][] calculateJacobian(int[] elementId, Node[] globalNodes, UniversalElement univElem){
        int numPoints = univElem.integrationPoints.length;
        int nNodes = elementId.length; // Uelastycznienie ilości węzłów!

        Node[] elementNodes = new Node[nNodes];
        for(int i = 0; i < nNodes; i++){
            elementNodes[i] = globalNodes[elementId[i]];
        }

        double[] x = new double[nNodes];
        double[] y = new double[nNodes];
        for (int i = 0; i < nNodes; i++) {
            x[i] = elementNodes[i].x;
            y[i] = elementNodes[i].y;
        }

        // UWAGA: Liczba 4 tutaj TO NIE SĄ WĘZŁY!
        // W 2D Jakobian to zawsze 4 składowe: dX/dXi, dY/dXi, dX/dEta, dY/dEta.
        double[][] jacobian = new double[numPoints][4];

        for (int p = 0; p < numPoints; p++) {
            for (int i = 0; i < nNodes; i++) {
                jacobian[p][0] += univElem.dN_dXi[p][i] * x[i];
                jacobian[p][1] += univElem.dN_dXi[p][i] * y[i];
                jacobian[p][2] += univElem.dN_dEta[p][i] * x[i];
                jacobian[p][3] += univElem.dN_dEta[p][i] * y[i];
            }
        }
        return jacobian;
    }

    public static double[] calculateDeterminant(double[][]jacobian){

        double [] determinant = new double[jacobian.length];

        for (int i = 0; i < jacobian.length; i++) {
            determinant[i] = (jacobian[i][0] * jacobian[i][3]) - (jacobian[i][1] * jacobian[i][2]);
        }
        return determinant;
    }

    public static double[][]calculateJacobianInverses(double[]determinant, double[][]jacobian){

        double [][] invertedJacobian = new double[jacobian.length][4];

        for (int i = 0; i < jacobian.length; i++) {
            invertedJacobian[i][0] =  jacobian[i][3] / determinant[i]; // J^-1_11
            invertedJacobian[i][1] = -jacobian[i][1] / determinant[i]; // J^-1_12
            invertedJacobian[i][2] = -jacobian[i][2] / determinant[i]; // J^-1_21
            invertedJacobian[i][3] =  jacobian[i][0] / determinant[i]; // J^-1_22
        }

        return invertedJacobian;
    }
}
