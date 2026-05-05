package pl.mamcarz.fem.math;

import pl.mamcarz.fem.model.IntegrationPoint;

public class UniversalElement {

    // Tablica punktów całkowania (dynamiczna długość)
    public final IntegrationPoint[] integrationPoints;

    // Macierze wartości: [numer_punktu_calkowania][numer_funkcji_ksztaltu]
    // Liczba funkcji kształtu dla elementu czworokątnego (C4) to zawsze 4.
    public final double[][] N;
    public final double[][] dN_dXi;
    public final double[][] dN_dEta;



    public UniversalElement(int schemeCount) {
        // 1. Pobieramy punkty z Twojej nowej klasy pl.mamcarz.fem.math.GaussIntegration
        this.integrationPoints = GaussIntegration.getPoints2D(schemeCount);
        int numPoints = integrationPoints.length;

        // 2. Inicjalizujemy tablice o dynamicznym rozmiarze
        this.N = new double[numPoints][4];
        this.dN_dXi = new double[numPoints][4];
        this.dN_dEta = new double[numPoints][4];

        // 3. Obliczamy wartości dla każdego punktu
        for (int i = 0; i < numPoints; i++) {
            double xi = integrationPoints[i].xi();
            double eta = integrationPoints[i].eta();

            // Funkcje kształtu N1..N4
            N[i][0] = 0.25 * (1.0 - xi) * (1.0 - eta);
            N[i][1] = 0.25 * (1.0 + xi) * (1.0 - eta);
            N[i][2] = 0.25 * (1.0 + xi) * (1.0 + eta);
            N[i][3] = 0.25 * (1.0 - xi) * (1.0 + eta);

            // Pochodne po Xi (dN/dXi)
            dN_dXi[i][0] = -0.25 * (1.0 - eta);
            dN_dXi[i][1] =  0.25 * (1.0 - eta);
            dN_dXi[i][2] =  0.25 * (1.0 + eta);
            dN_dXi[i][3] = -0.25 * (1.0 + eta);

            // Pochodne po Eta (dN/dEta)
            dN_dEta[i][0] = -0.25 * (1.0 - xi);
            dN_dEta[i][1] = -0.25 * (1.0 + xi);
            dN_dEta[i][2] =  0.25 * (1.0 + xi);
            dN_dEta[i][3] =  0.25 * (1.0 - xi);
        }


    }
}