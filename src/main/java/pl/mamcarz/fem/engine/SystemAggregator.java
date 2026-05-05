package pl.mamcarz.fem.engine;

public class SystemAggregator {

    public final double[][] globalH;
    public final double[][] globalC;
    public final double[] globalP;

    public SystemAggregator(int totalNodes) {
        this.globalH = new double[totalNodes][totalNodes];
        this.globalC = new double[totalNodes][totalNodes];
        this.globalP = new double[totalNodes];
    }

    // Nowa metoda - przyjmuje macierze jednego elementu i od razu je agreguje
    public void addLocalMatrices(int[] nodeIds, double[][] localH, double[][] localC, double[] localP) {
        int nNodes = nodeIds.length; // Pozbywamy się magicznej liczby!

        for (int i = 0; i < nNodes; i++) {
            int globalI = nodeIds[i];
            globalP[globalI] += localP[i];

            for (int j = 0; j < nNodes; j++) {
                int globalJ = nodeIds[j];
                globalH[globalI][globalJ] += localH[i][j];
                globalC[globalI][globalJ] += localC[i][j];
            }
        }
    }
}