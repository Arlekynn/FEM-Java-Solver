package pl.mamcarz.fem.model;

public class Element {
    // ID węzłów tworzących element
    public int[] nodeIds;

    public Element(int[] nodeIds) {
        this.nodeIds = nodeIds;
    }
}