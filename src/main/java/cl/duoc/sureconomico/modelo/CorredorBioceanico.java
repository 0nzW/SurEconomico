package cl.duoc.sureconomico.modelo;

public class CorredorBioceanico extends ReporteIndicadorEconomico {

    private double capacidadCarga;
    private int aduanasConectadas;

    public CorredorBioceanico(
            String codigoPais,
            String sectorProductivo,
            int anioFiscal,
            double volumenIntercambioUSD,
            double capacidadCarga,
            int aduanasConectadas){
        super(codigoPais, sectorProductivo,anioFiscal,volumenIntercambioUSD);

        if (capacidadCarga<=0||capacidadCarga>120_000){
            throw new IllegalArgumentException("La capacidad debe ser mayor que 0 y hasta 120.000.");
        }
        if (aduanasConectadas < 1 || aduanasConectadas>4){
            throw new IllegalArgumentException("Las aduanas conectadas deben estar entre 1 y 4.");
        }

        this.capacidadCarga=capacidadCarga;
        this.aduanasConectadas=aduanasConectadas;
    }

    @Override
    public double calcularFondoEstimado(){
        return 210_000 + (45_000 * aduanasConectadas);
    }


}

