package model;

public class ImpuestoResultado {

    private final double tarifaAplicada;
    private final double impuestoBase;
    private final double ajusteAntiguedad;
    private final double ajusteUso;
    private final double total;

    public ImpuestoResultado(double tarifaAplicada, double impuestoBase, double ajusteAntiguedad, double ajusteUso) {
        this.tarifaAplicada = tarifaAplicada;
        this.impuestoBase = impuestoBase;
        this.ajusteAntiguedad = ajusteAntiguedad;
        this.ajusteUso = ajusteUso;
        this.total = impuestoBase + ajusteAntiguedad + ajusteUso;
    }

    public double getTarifaAplicada() { return tarifaAplicada; }
    public double getImpuestoBase() { return impuestoBase; }
    public double getAjusteAntiguedad() { return ajusteAntiguedad; }
    public double getAjusteUso() { return ajusteUso; }
    public double getTotal() { return total; }
}