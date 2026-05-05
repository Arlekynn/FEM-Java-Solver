package pl.mamcarz.fem.math;

import pl.mamcarz.fem.model.GlobalData;
import pl.mamcarz.fem.model.IntegrationPoint;
import pl.mamcarz.fem.model.Node;

public class MatrixHbcCalculator {

    private MatrixHbcCalculator() {
        throw new IllegalStateException("Utility class!");
    }

    public static double[][] calculate(int[]elementId, Node[]globalNodes, GlobalData data, int schemeCount) {
        double[][] Hbc = new double[4][4];

        Node[] elementNodes = new Node[4];

        for(int i =0;i<4;i++){
            elementNodes[i] = globalNodes[elementId[i]];
        }

        // Pobieramy punkty 1D z Twojej zaktualizowanej klasy
        IntegrationPoint[] points1D = GaussIntegration.getPoints1D(schemeCount);

        // Tablica definiująca, które indeksy (0-3) tworzą poszczególne krawędzie
        int[][] edges = {
                {0, 1}, // Bok 1 (Dół)[cite: 2]
                {1, 2}, // Bok 2 (Prawa)[cite: 2]
                {2, 3}, // Bok 3 (Góra)[cite: 2]
                {3, 0}  // Bok 4 (Lewa)[cite: 2]
        };

        for (int e = 0; e < 4; e++) {
            Node n1 = elementNodes[edges[e][0]];
            Node n2 = elementNodes[edges[e][1]];

            // Krawędź ma warunek brzegowy tylko wtedy, gdy OBA jej węzły leżą na brzegu[cite: 2]
            if (n1.isBoundary && n2.isBoundary) {

                // Obliczamy długość krawędzi (L) z twierdzenia Pitagorasa
                double L = Math.sqrt(Math.pow(n2.x - n1.x, 2) + Math.pow(n2.y - n1.y, 2));
                double detJ = L / 2.0; // Jakobian dla 1D to połowa długości krawędzi[cite: 2]

                // Całkowanie po krawędzi
                for (IntegrationPoint ip : points1D) {
                    // Współrzędna z układu 1D. Zakładam, że w rekordzie 1D przechowujesz ją w xi
                    double t = ip.xi();
                    double weight = ip.weight();

                    double xi = 0, eta = 0;

                    // Definiujemy współrzędne 2D dla punktu leżącego na danej krawędzi
                    if (e == 0) { xi = t; eta = -1.0; }      // Dół[cite: 2]
                    else if (e == 1) { xi = 1.0; eta = t; }  // Prawa[cite: 2]
                    else if (e == 2) { xi = -t; eta = 1.0; } // Góra[cite: 2]
                    else if (e == 3) { xi = -1.0; eta = -t; }// Lewa[cite: 2]

                    // Funkcje kształtu N1..N4 dla wyznaczonego punktu brzegowego
                    double[] N = new double[4];
                    N[0] = 0.25 * (1.0 - xi) * (1.0 - eta);
                    N[1] = 0.25 * (1.0 + xi) * (1.0 - eta);
                    N[2] = 0.25 * (1.0 + xi) * (1.0 + eta);
                    N[3] = 0.25 * (1.0 - xi) * (1.0 + eta);

                    // Tworzenie lokalnej macierzy Hbc
                    for (int i = 0; i < 4; i++) {
                        for (int j = 0; j < 4; j++) {
                            // Sumowanie: alfa * N_i * N_j * waga * detJ[cite: 2]
                            Hbc[i][j] += data.alpha() * N[i] * N[j] * weight * detJ;
                        }
                    }
                }
            }
        }
        return Hbc;
    }
}