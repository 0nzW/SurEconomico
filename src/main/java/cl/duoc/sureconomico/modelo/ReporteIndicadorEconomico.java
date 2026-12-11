package cl.duoc.sureconomico.modelo;

import java.util.Date;

public abstract class ReporteIndicadorEconomico {

    private String codigoPais;
    private String sectorProductivo;
    private int anioFiscal;
    private double volumenCambioUSD;

    protected ReporteIndicadorEconomico(
            String codigoPais,
            String sectorProductivo,
            int anioFiscal,
            double volumenCambioUS) {
        this.codigoPais = codigoPais;
        this.sectorProductivo = sectorProductivo;
        this.anioFiscal = anioFiscal;
        this.volumenCambioUSD = volumenCambioUS;
    }

    public String getCodigoPais(){
                return codigoPais;
    }
    public String getSectorProductivo(){
                return sectorProductivo;
    }
    public int getAnioFiscal(){
                return anioFiscal;
    }
    public double getVolumenCambioUSD(){
                return volumenCambioUSD;
    }
    public abstract double calcularFondoEstimado();

}
