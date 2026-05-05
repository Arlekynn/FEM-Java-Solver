package pl.mamcarz.fem.math;

import pl.mamcarz.fem.model.GlobalData;
import pl.mamcarz.fem.model.IntegrationPoint;
import pl.mamcarz.fem.model.Node;

public class VectorPCalculator {

    private VectorPCalculator() {
        throw new IllegalStateException("Utility class!");
    }

    public static double[] calculate(int[]elementId, Node[]globalNodes, GlobalData data, int schemeCount) {
        double[] P = new double[4];

        Node[] elementNodes = new Node[4];

        for(int i =0;i<4;i++){
            elementNodes[i] = globalNodes[elementId[i]];
        }

        IntegrationPoint[] points1D = GaussIntegration.getPoints1D(schemeCount);

        int[][] edges = {
                {0, 1}, {1, 2}, {2, 3}, {3, 0}
        };

        for (int e = 0; e < 4; e++) {
            Node n1 = elementNodes[edges[e][0]];
            Node n2 = elementNodes[edges[e][1]];

            if (n1.isBoundary && n2.isBoundary) {

                double L = Math.sqrt(Math.pow(n2.x - n1.x, 2) + Math.pow(n2.y - n1.y, 2));
                double detJ = L / 2.0; // Jakobian 1D[cite: 2]

                for (IntegrationPoint ip : points1D) {
                    double t = ip.xi();
                    double weight = ip.weight();

                    double xi = 0, eta = 0;

                    if (e == 0) { xi = t; eta = -1.0; }
                    else if (e == 1) { xi = 1.0; eta = t; }
                    else if (e == 2) { xi = -t; eta = 1.0; }
                    else if (e == 3) { xi = -1.0; eta = -t; }

                    double[] N = new double[4];
                    N[0] = 0.25 * (1.0 - xi) * (1.0 - eta);
                    N[1] = 0.25 * (1.0 + xi) * (1.0 - eta);
                    N[2] = 0.25 * (1.0 + xi) * (1.0 + eta);
                    N[3] = 0.25 * (1.0 - xi) * (1.0 + eta);

                    // Tworzenie lokalnego wektora obciążeń
                    for (int i = 0; i < 4; i++) {
                        // Sumowanie: alfa * t_ot * N_i * waga * detJ[cite: 2]
                        P[i] += data.alpha() * data.tAmbient() * N[i] * weight * detJ;
                    }
                }
            }
        }
        return P;
    }
}