package EmpresaAgricola;
import java.util.ArrayList;

public class Fruta {
	/*
	 * LA extensión del terreno debe ser mínimo de 0.5 hectáreas
	 * Tampoco debe ser mayor a 10 hectáreas
	 * El tiempo de cosecha debe ser un valor de entre 1 y 6
	 * Cada fruta puede tener uno o más periodos de cosecha
	 * LA cantidad estimada de cosecha debe ser un valor entre 0.5 y hasta 200
	 * */
	private String nombre;
    private double extensionTerreno;
    private double limiteTerreno;
    private double costoPromedioTonelada;
    private double precioVentaTonelada;

    private ArrayList<Periodo> periodos;

    public Fruta(String nombre,
                  double extensionTerreno,
                  double limiteTerreno,
                  double costoPromedioTonelada,
                  double precioVentaTonelada) {

        if (limiteTerreno > 10) {
            throw new IllegalArgumentException(
                    "El límite de terreno no puede ser mayor a 10 hectáreas.");
        }

        this.nombre = nombre;
        this.limiteTerreno = limiteTerreno;

        setExtensionTerreno(extensionTerreno);
        setCostoPromedioTonelada(costoPromedioTonelada);
        setPrecioVentaTonelada(precioVentaTonelada);

        periodos = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public double getExtensionTerreno() {
        return extensionTerreno;
    }

    public void setExtensionTerreno(double extensionTerreno) {

        if (extensionTerreno < 0.5 ||
            extensionTerreno > limiteTerreno) {

            throw new IllegalArgumentException(
                    "La extensión del terreno es inválida.");
        }

        this.extensionTerreno = extensionTerreno;
    }

    public double getCostoPromedioTonelada() {
        return costoPromedioTonelada;
    }

    public void setCostoPromedioTonelada(double costoPromedioTonelada) {

        if (costoPromedioTonelada <= 0) {
            throw new IllegalArgumentException(
                    "El costo promedio debe ser mayor a cero.");
        }

        this.costoPromedioTonelada = costoPromedioTonelada;
    }

    public double getPrecioVentaTonelada() {
        return precioVentaTonelada;
    }

    public void setPrecioVentaTonelada(double precioVentaTonelada) {

        double minimo = costoPromedioTonelada * 1.05;
        double maximo = costoPromedioTonelada * 1.30;

        if (precioVentaTonelada <= costoPromedioTonelada) {
            throw new IllegalArgumentException(
                    "El precio debe ser mayor al costo.");
        }

        if (precioVentaTonelada < minimo ||
            precioVentaTonelada > maximo) {

            throw new IllegalArgumentException(
                    "El precio debe estar entre 5% y 30% sobre el costo.");
        }

        this.precioVentaTonelada = precioVentaTonelada;
    }

    public void agregarPeriodo(Periodo periodo) {
        periodos.add(periodo);
    }

    public void eliminarPeriodo(int numeroPeriodo) {

        boolean eliminado = false;

        for (Periodo p : periodos) {

            if (p.getNumeroPeriodo() == numeroPeriodo) {
                periodos.remove(p);
                eliminado = true;
                break;
            }
        }

        if (!eliminado) {
            throw new IllegalArgumentException(
                    "No existe el periodo.");
        }
    }

    public double calcularCostoTotalPeriodo(Periodo periodo) {

        double toneladasTotales =
                extensionTerreno *
                periodo.getCantidadEstimadaPorHectarea();

        return toneladasTotales * costoPromedioTonelada;
    }

    public double calcularGananciaPeriodo(Periodo periodo) {

        double toneladasTotales =
                extensionTerreno *
                periodo.getCantidadEstimadaPorHectarea();

        double ingresos =
                toneladasTotales * precioVentaTonelada;

        double costos =
                toneladasTotales * costoPromedioTonelada;

        return ingresos - costos;
    }

    public ArrayList<Periodo> getPeriodos() {
        return periodos;
    }

    @Override
    public String toString() {

        return "\nNombre: " + nombre +
               "\nExtensión terreno: " + extensionTerreno +
               "\nCosto promedio/Ton: $" + costoPromedioTonelada +
               "\nPrecio venta/Ton: $" + precioVentaTonelada;
    }

}
