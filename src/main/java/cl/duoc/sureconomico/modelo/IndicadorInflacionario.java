package cl.duoc.sureconomico.modelo;

import cl.duoc.sureconomico.enums.RegimenCambiario;

public class IndicadorInflacionario extends ReporteIndicadorEconomico{
    private double variacionInteranual;
    private RegimenCambiario regimenCambiario;

    public IndicadorInflacionario(
            String codigoPais,
            String sectorProductivo,
            int anioFiscal,
            double volumenIntercambioUSD,
            double variacionInteranual,
            RegimenCambiario regimenCambiario
    ){
        super(codigoPais, sectorProductivo, anioFiscal, volumenIntercambioUSD);

        if (variacionInteranual <0.5 || variacionInteranual>300){
            throw new IllegalArgumentException("La variacion debe estar entre 0.5 y 300");
        }
        if (regimenCambiario==null){
            throw new IllegalArgumentException("El regimen cambiario es obligatorio");
        }

        this.variacionInteranual=variacionInteranual;
        this.regimenCambiario = regimenCambiario;
    }

    @Override
    public double calcularFondoEstimado() {
        double fondo = 85_000;
        if (variacionInteranual>15){
            fondo += 40_000;
        }
        return fondo;
    }
}
