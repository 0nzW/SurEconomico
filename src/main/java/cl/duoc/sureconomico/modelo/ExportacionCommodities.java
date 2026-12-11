package cl.duoc.sureconomico.modelo;
import cl.duoc.sureconomico.enums.*;

public class ExportacionCommodities extends ReporteIndicadorEconomico{
    private double tonelajeEmbarcado;
    private VolatilidadPrecio volatilidadPrecio;

    public ExportacionCommodities(
            String codigoPais,
            String sectorProductivo,
            int anioFiscal,
            double volumenIntercambioUSD,
            double tonelajeEmbarcado,
            VolatilidadPrecio volatilidadPrecio){
        super(codigoPais,sectorProductivo,anioFiscal,volumenIntercambioUSD);

        if (tonelajeEmbarcado<=0 || tonelajeEmbarcado>250_000){
            throw new IllegalArgumentException("El tonelaje debe ser mayor que 0 y hasta 250.000");
        }
        if (volatilidadPrecio==null){
            throw new IllegalArgumentException("La volatilidad es obligatoria");
        }
        this.tonelajeEmbarcado = tonelajeEmbarcado;
        this.volatilidadPrecio = volatilidadPrecio;
    }


    @Override
    public double calcularFondoEstimado(){
        double fondo=150_000;
        if (volatilidadPrecio == VolatilidadPrecio.CRITICA) {
            fondo += 65_000;
        } else if (volatilidadPrecio == VolatilidadPrecio.ESTABLE) {
            fondo-= 25_000;
        }
        return fondo;
    }

}
