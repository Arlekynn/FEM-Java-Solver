package pl.mamcarz.fem.model;

public class Node {
    public double x, y;
    public double t; // Temperatura w tym węźle
    public boolean isBoundary = false;

    public Node(double x, double y, boolean isBoundary,double tInitial) {
        this.x = x;
        this.y = y;
        this.isBoundary = isBoundary;
        this.t = tInitial;
    }
}