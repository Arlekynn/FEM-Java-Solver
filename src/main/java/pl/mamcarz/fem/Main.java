package pl.mamcarz.fem;

public class Main {
    public static void main(String[] args) {
        // 1. Odczyt danych
        DataReader reader = new DataReader();
        GlobalData data = reader.readData("test_case.csv");

        // 2. Budowa siatki
        Mesh mesh = new Mesh(data);

        // 3. Tworzymy "zbiornik" na układ globalny
        SystemAggregator aggregator = new SystemAggregator(mesh.nodes.length);

        // 4. Obliczamy macierze lokalne i od razu wrzucamy do zbiornika
        LocalAssembler localAssembler = new LocalAssembler();
        localAssembler.assembleAndAggregate(mesh, data, aggregator);

        // 5. Uruchomienie silnika symulacji
        EquationSolver myMathLibrary = new EjmlSolver();
        TimeSimulation sim = new TimeSimulation(myMathLibrary);
        sim.runSimulation(data, aggregator, mesh.nodes);

        // Reszta Twojego kodu... (generowanie PNG)
        System.out.println("Projekt zakończony sukcesem!");


        double[][][] history = sim.getHistory();

// Ustalenie stałej skali kolorów (np. od 20 stopni do 1200 stopni)
        double minT = Math.min(data.tInitial(), data.tAmbient());
        double maxT = Math.max(data.tInitial(), data.tAmbient());

// Wygenerowanie obrazków
        ImageExporter.exportToPNG(history, minT, maxT);
    }
}