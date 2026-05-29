package FabricaDeRopa;

public class Lote {
	 private int numeroLote;
	    private int numeroPiezas;
	    private String fechaFabricacion;
	    private Prenda prenda;

	    public Lote(int numeroLote, int numeroPiezas,
	                String fechaFabricacion, Prenda prenda) {

	        this.numeroLote = numeroLote;
	        this.fechaFabricacion = fechaFabricacion;
	        this.prenda = prenda;

	        setNumeroPiezas(numeroPiezas);
	    }

	    public int getNumeroLote() {
	        return numeroLote;
	    }

	    public void setNumeroLote(int numeroLote) {
	        this.numeroLote = numeroLote;
	    }

	    public int getNumeroPiezas() {
	        return numeroPiezas;
	    }

	    public void setNumeroPiezas(int numeroPiezas) {

	        if (numeroPiezas < 50 || numeroPiezas > 350) {
	            throw new IllegalArgumentException(
	                    "El número de piezas debe estar entre 50 y 350.");
	        }

	        this.numeroPiezas = numeroPiezas;
	    }

	    public String getFechaFabricacion() {
	        return fechaFabricacion;
	    }

	    public void setFechaFabricacion(String fechaFabricacion) {
	        this.fechaFabricacion = fechaFabricacion;
	    }

	    public Prenda getPrenda() {
	        return prenda;
	    }

	    public void setPrenda(Prenda prenda) {
	        this.prenda = prenda;
	    }

	    public double calcularCostoProduccionLote() {
	        return prenda.getCostoProduccion() * numeroPiezas;
	    }

	    public double calcularMontoRecuperacion() {

	        double precioVentaPieza = prenda.calcularPrecioVentaPieza();

	        double precioFinalPieza = precioVentaPieza * 1.05;

	        return precioFinalPieza * numeroPiezas;
	    }

	    @Override
	    public String toString() {

	        return "\nNúmero de lote: " + numeroLote +
	               "\nNúmero de piezas: " + numeroPiezas +
	               "\nFecha fabricación: " + fechaFabricacion +
	               "\nCosto producción lote: $" + calcularCostoProduccionLote() +
	               "\nMonto recuperación: $" + calcularMontoRecuperacion() +
	               "\n" + prenda.toString();
	    }

}
