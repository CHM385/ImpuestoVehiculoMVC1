package model;

public class Vehiculo {

    private String marcaModelo;
    private int anioFabricacion;
    private int cilindraje;
    private double avaluoComercial;
    private TipoUso tipoUso;

    public enum TipoUso { PARTICULAR, PUBLICO }

    public Vehiculo(String marcaModelo, int anioFabricacion, int cilindraje, double avaluoComercial, TipoUso tipoUso) {
        this.marcaModelo = marcaModelo;
        this.anioFabricacion = anioFabricacion;
        this.cilindraje = cilindraje;
        this.avaluoComercial = avaluoComercial;
        this.tipoUso = tipoUso;
    }

    public String getMarcaModelo() { return marcaModelo; }
    public int getAnioFabricacion() { return anioFabricacion; }
    public int getCilindraje() { return cilindraje; }
    public double getAvaluoComercial() { return avaluoComercial; }
    public TipoUso getTipoUso() { return tipoUso; }
}