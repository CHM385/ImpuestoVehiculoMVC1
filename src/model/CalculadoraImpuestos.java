package model;

import java.time.Year;

public class CalculadoraImpuestos {

    public ImpuestoResultado calcular(Vehiculo v) {
        double tarifa = obtenerTarifa(v.getAvaluoComercial());
        double impuestoBase = v.getAvaluoComercial() * tarifa;

        int anioActual = Year.now().getValue();
        int antiguedad = Math.max(0, anioActual - v.getAnioFabricacion());

        double ajusteAntiguedad = 0;
        if (antiguedad >= 5 && antiguedad <= 9) ajusteAntiguedad = -0.05 * impuestoBase;
        else if (antiguedad >= 10) ajusteAntiguedad = -0.10 * impuestoBase;

        double ajusteUso = (v.getTipoUso() == Vehiculo.TipoUso.PUBLICO) ? (0.08 * impuestoBase) : 0;

        return new ImpuestoResultado(tarifa, impuestoBase, ajusteAntiguedad, ajusteUso);
    }

    private double obtenerTarifa(double avaluo) {
        if (avaluo < 50_000_000) return 0.015;
        if (avaluo < 100_000_000) return 0.02;
        return 0.025;
    }
}