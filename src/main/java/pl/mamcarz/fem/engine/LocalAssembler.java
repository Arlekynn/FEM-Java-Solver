package pl.mamcarz.fem.engine;

import pl.mamcarz.fem.math.*;
import pl.mamcarz.fem.model.Element;
import pl.mamcarz.fem.model.GlobalData;
import pl.mamcarz.fem.model.Mesh;

public class LocalAssembler {

    // Dodaliśmy aggregator jako argument
    public void assembleAndAggregate(Mesh mesh, GlobalData data, SystemAggregator aggregator) {
        UniversalElement universalElement = new UniversalElement(3);

        for (Element element : mesh.elements) {

            // 1. Wyliczamy lokalną matematykę (to samo co było)
            double[][] jacobian = JacobianCalculator.calculateJacobian(element.nodeIds, mesh.nodes, universalElement);
            double[] determinant = JacobianCalculator.calculateDeterminant(jacobian);
            double[][] jacobianInverses = JacobianCalculator.calculateJacobianInverses(determinant, jacobian);

            double[][] hMatrix = MatrixHCalculator.calculateMatrixH(universalElement, data, determinant, jacobianInverses);
            double[][] cMatrix = MatrixCCalculator.calculateCMatrix(universalElement, data, determinant);
            double[][] hbcMatrix = MatrixHbcCalculator.calculate(element.nodeIds, mesh.nodes, data, 3);
            double[] vectorP = VectorPCalculator.calculate(element.nodeIds, mesh.nodes, data, 3);

            // 2. Dodajemy warunek brzegowy (Hbc) do lokalnej macierzy H
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    hMatrix[i][j] += hbcMatrix[i][j];
                }
            }

            // 3. Wrzucamy wszystko od razu do agregatora globalnego i zapominamy!
            aggregator.addLocalMatrices(element.nodeIds, hMatrix, cMatrix, vectorP);
        }
    }
}