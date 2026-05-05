package pl.mamcarz.fem.engine;

import pl.mamcarz.fem.model.GlobalData;
import pl.mamcarz.fem.model.Node;

public class TimeSimulation {

    private double[][][] simulationHistory;

    // Klasa nie wie, jakiej biblioteki używa! Zna tylko interfejs.
    private final EquationSolver solver;

    // Konstruktor wstrzykujący zależność
    public TimeSimulation(EquationSolver solver) {
        this.solver = solver;
    }

    public void runSimulation(GlobalData data, SystemAggregator aggregator, Node[] globalNodes) {
        int totalNodes = globalNodes.length;
        double dt = data.dt();
        double totalTime = data.tTotal();
        int totalSteps = (int) (totalTime / dt);

        simulationHistory = new double[totalSteps][data.nW()][data.nH()];

        double[] currentT = new double[totalNodes];
        for (int i = 0; i < totalNodes; i++) {
            currentT[i] = globalNodes[i].t;
        }

        // OPTYMALIZACJA: [A] = [H] + [C]/dt
        // Macierz A nie zmienia się w czasie, więc liczymy ją tylko RAZ przed pętlą!
        double[][] A = new double[totalNodes][totalNodes];
        for (int i = 0; i < totalNodes; i++) {
            for (int j = 0; j < totalNodes; j++) {
                A[i][j] = aggregator.globalH[i][j] + (aggregator.globalC[i][j] / dt);
            }
        }

        int stepIdx = 0;
        for (double time = dt; time <= totalTime; time += dt) {

            // Obliczamy wektor {B} = ([C] / dt) * {T_old} + {P}
            double[] B = new double[totalNodes];
            for (int i = 0; i < totalNodes; i++) {
                double sumC_T = 0;
                for (int j = 0; j < totalNodes; j++) {
                    sumC_T += (aggregator.globalC[i][j] / dt) * currentT[j];
                }
                B[i] = sumC_T + aggregator.globalP[i];
            }

            // Rozwiązujemy układ równań używając wstrzykniętego solvera!
            double[] nextT = solver.solve(A, B);

            logStep(nextT, stepIdx, data.nW(), data.nH());
            System.out.printf("Krok %d/%d zakończony.\n", stepIdx + 1, totalSteps);

            currentT = nextT;
            stepIdx++;
        }
    }

    private void logStep(double[] currentT, int step, int nW, int nH) {
        for (int i = 0; i < nW; i++) {
            for (int j = 0; j < nH; j++) {
                int globalIdx = i * nH + j;
                simulationHistory[step][i][j] = currentT[globalIdx];
            }
        }
    }

    public double[][][] getHistory() {
        return simulationHistory;
    }
}