package EmpresaAgricola;

public class Periodo {
	private int numeroPeriodo;
    private int tiempoCosecha;
    private double cantidadEstimadaPorHectarea;

    public Periodo(int numeroPeriodo,
                    int tiempoCosecha,
                    double cantidadEstimadaPorHectarea) {

        this.numeroPeriodo = numeroPeriodo;

        setTiempoCosecha(tiempoCosecha);
        setCantidadEstimadaPorHectarea(
                cantidadEstimadaPorHectarea);
    }

    public int getNumeroPeriodo() {
        return numeroPeriodo;
    }

    public void setNumeroPeriodo(int numeroPeriodo) {
        this.numeroPeriodo = numeroPeriodo;
    }

    public int getTiempoCosecha() {
        return tiempoCosecha;
    }

    public void setTiempoCosecha(int tiempoCosecha) {

        if (tiempoCosecha < 1 || tiempoCosecha > 6) {
            throw new IllegalArgumentException(
                    "El tiempo de cosecha debe ser entre 1 y 6.");
        }

        this.tiempoCosecha = tiempoCosecha;
    }

    public double getCantidadEstimadaPorHectarea() {
        return cantidadEstimadaPorHectarea;
    }

    public void setCantidadEstimadaPorHectarea(
            double cantidadEstimadaPorHectarea) {

        if (cantidadEstimadaPorHectarea < 0.5 ||
            cantidadEstimadaPorHectarea > 200) {

            throw new IllegalArgumentException(
                    "Cantidad estimada inválida.");
        }

        this.cantidadEstimadaPorHectarea =
                cantidadEstimadaPorHectarea;
    }

    @Override
    public String toString() {

        return "\nNúmero periodo: " + numeroPeriodo +
               "\nTiempo cosecha: " + tiempoCosecha +
               "\nCantidad estimada por hectárea: " +
               cantidadEstimadaPorHectarea + " toneladas";
    }

}
