package pl.mamcarz.fem.model;

public record IntegrationPoint(double xi, double eta, double zeta, double weight) {

    public IntegrationPoint(double xi, double weight) {
        this(xi, 0.0, 0.0, weight);
    }

    public IntegrationPoint(double xi, double eta, double weight) {
        this(xi, eta, 0.0, weight);
    }
}