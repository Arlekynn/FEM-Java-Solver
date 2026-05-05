package pl.mamcarz.fem.math;

import pl.mamcarz.fem.model.IntegrationPoint;

public class GaussIntegration {

    /**
     * Wewnętrzna klasa/rekord do trzymania bazowych punktów i wag 1D.
     */
    private static class GaussData1D {
        final double[] points;
        final double[] weights;

        GaussData1D(double[] points, double[] weights) {
            this.points = points;
            this.weights = weights;
        }
    }

    /**
     * Metoda pomocnicza - przechowuje matematyczne definicje schematów (od 1 do 5 punktów).
     */
    private static GaussData1D get1DData(int schemeCount) {
        switch (schemeCount) {
            case 1:
                return new GaussData1D(
                        new double[]{0.0},
                        new double[]{2.0}
                );

            case 2:
                double p2 = 1.0 / Math.sqrt(3.0);
                return new GaussData1D(
                        new double[]{-p2, p2},
                        new double[]{1.0, 1.0}
                );

            case 3:
                double p3 = Math.sqrt(0.6);
                return new GaussData1D(
                        new double[]{-p3, 0.0, p3},
                        new double[]{5.0 / 9.0, 8.0 / 9.0, 5.0 / 9.0}
                );

            case 4:
                double p4a = Math.sqrt(3.0 / 7.0 - 2.0 / 7.0 * Math.sqrt(6.0 / 5.0));
                double p4b = Math.sqrt(3.0 / 7.0 + 2.0 / 7.0 * Math.sqrt(6.0 / 5.0));
                double w4a = (18.0 + Math.sqrt(30.0)) / 36.0;
                double w4b = (18.0 - Math.sqrt(30.0)) / 36.0;
                return new GaussData1D(
                        new double[]{-p4b, -p4a, p4a, p4b},
                        new double[]{w4b, w4a, w4a, w4b}
                );

            case 5:
                double p5a = (1.0 / 3.0) * Math.sqrt(5.0 - 2.0 * Math.sqrt(10.0 / 7.0));
                double p5b = (1.0 / 3.0) * Math.sqrt(5.0 + 2.0 * Math.sqrt(10.0 / 7.0));
                double w50 = 128.0 / 225.0;
                double w5a = (322.0 + 13.0 * Math.sqrt(70.0)) / 900.0;
                double w5b = (322.0 - 13.0 * Math.sqrt(70.0)) / 900.0;
                return new GaussData1D(
                        new double[]{-p5b, -p5a, 0.0, p5a, p5b},
                        new double[]{w5b, w5a, w50, w5a, w5b}
                );

            default:
                throw new IllegalArgumentException("Obsługiwane są tylko schematy od 1 do 5 punktów. Podano: " + schemeCount);
        }
    }

    // ==========================================
    // METODY DO GENEROWANIA PUNKTÓW CAŁKOWANIA
    // ==========================================

    /**
     * Zwraca gotową tablicę punktów 1D.
     */
    public static IntegrationPoint[] getPoints1D(int schemeCount) {
        GaussData1D data = get1DData(schemeCount);
        IntegrationPoint[] points1D = new IntegrationPoint[schemeCount];

        for (int i = 0; i < schemeCount; i++) {
            // Zakładam, że klasa pl.mamcarz.fem.model.IntegrationPoint ma konstruktor przyjmujący 1 współrzędną i wagę
            points1D[i] = new IntegrationPoint(data.points[i], data.weights[i]);
        }

        return points1D;
    }

    /**
     * Zwraca gotową tablicę punktów 2D.
     * Zachowana kompatybilność z Twoim starym kodem!
     */
    public static IntegrationPoint[] getPoints2D(int schemeCount) {
        GaussData1D data = get1DData(schemeCount);
        int totalPoints = schemeCount * schemeCount;
        IntegrationPoint[] points2D = new IntegrationPoint[totalPoints];
        int index = 0;

        for (int i = 0; i < schemeCount; i++) {
            for (int j = 0; j < schemeCount; j++) {
                double xi = data.points[j];
                double eta = data.points[i];
                double weight2D = data.weights[j] * data.weights[i];

                points2D[index] = new IntegrationPoint(xi, eta, weight2D);
                index++;
            }
        }

        return points2D;
    }


    public static IntegrationPoint[] getPoints3D(int schemeCount) {
        GaussData1D data = get1DData(schemeCount);
        int totalPoints = schemeCount * schemeCount * schemeCount;
        IntegrationPoint[] points3D = new IntegrationPoint[totalPoints];
        int index = 0;

        // Pętle dla 3D (zeta, eta, xi)
        for (int k = 0; k < schemeCount; k++) {
            for (int i = 0; i < schemeCount; i++) {
                for (int j = 0; j < schemeCount; j++) {
                    double xi = data.points[j];
                    double eta = data.points[i];
                    double zeta = data.points[k];
                    double weight3D = data.weights[j] * data.weights[i] * data.weights[k];

                    // Zakładam, że klasa pl.mamcarz.fem.model.IntegrationPoint ma konstruktor dla 3D
                    points3D[index] = new IntegrationPoint(xi, eta, zeta, weight3D);
                    index++;
                }
            }
        }

        return points3D;
    }
}