package pl.mamcarz.fem.model;

public class Mesh {
    public Node[] nodes;
    public Element[] elements;

    public Mesh(GlobalData data) {
        int totalNodes = data.nH() * data.nW();
        int totalElements = (data.nH() - 1) * (data.nW() - 1);

        nodes = new Node[totalNodes];
        elements = new Element[totalElements];

        double dx = data.width() / (data.nW() - 1);
        double dy = data.height() / (data.nH() - 1);

        // 1. Generowanie węzłów (Nodes)
        int nodeId = 0;
        for (int i = 0; i < data.nW(); i++) {
            for (int j = 0; j < data.nH(); j++) {
                boolean isBoundary = false;
                double x = i * dx;
                double y = j * dy;

                // [PRO-TIP] W numeryce z powodu zaokrągleń ułamków lepiej używać przybliżeń
                // np. Math.abs(x - data.width()) < 1e-6, ale na razie zostawiam Twój kod:
                if (x == 0 || x == data.width() || y == 0 || y == data.height()) {
                    isBoundary = true;
                }

                nodes[nodeId] = new Node(x, y, isBoundary, data.tInitial());
                nodeId++;
            }
        }

        // 2. Generowanie topologii elementów (Elements)
        int elementId = 0;
        for (int i = 0; i < data.nW() - 1; i++) {
            for (int j = 0; j < data.nH() - 1; j++) {
                int[] elementNodesIds = new int[4];
                elementNodesIds[0] = j + i * data.nH();
                elementNodesIds[1] = j + (i + 1) * data.nH();
                elementNodesIds[2] = j + 1 + (i + 1) * data.nH();
                elementNodesIds[3] = j + 1 + i * data.nH();

                // Tworzymy "pusty" element - przekazujemy mu tylko informację o węzłach
                elements[elementId] = new Element(elementNodesIds);
                elementId++;
            }
        }
    }
}