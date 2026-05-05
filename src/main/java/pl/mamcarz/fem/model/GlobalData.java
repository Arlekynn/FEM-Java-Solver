package pl.mamcarz.fem.model;

public record GlobalData(
        double height,
        double width,
        int nH,
        int nW,
        double k,
        double c,
        double rho,
        double tTotal,
        double dt,
        double tAmbient,
        double alpha,
        double tInitial
) {}