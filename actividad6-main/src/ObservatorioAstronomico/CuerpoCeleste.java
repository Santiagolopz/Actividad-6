package ObservatorioAstronomico;
import java.util.ArrayList;

public class CuerpoCeleste {
	/*
	 * La longitud y latitud no deben ser mayores a 180° ni deben ser negativas
	 * Un cuerpo celeste puede tener múltiples observaciones
	 * El desplazamiento se calcula respecto a otra observación del mismo cuerpo
	 */
	private String nombre;

    private double latitud;
    private String orientacionLatitud;

    private double longitud;
    private String orientacionLongitud;

    private double distancia;
    private String unidadDistancia;

    private String composicion;

    private ArrayList<Observacion> observaciones;

    public CuerpoCeleste(String nombre,
                         double latitud,
                         String orientacionLatitud,
                         double longitud,
                         String orientacionLongitud,
                         double distancia,
                         String unidadDistancia,
                         String composicion) {

        this.nombre = nombre;

        setLatitud(latitud);
        setOrientacionLatitud(orientacionLatitud);

        setLongitud(longitud);
        setOrientacionLongitud(orientacionLongitud);

        setDistancia(distancia);
        setUnidadDistancia(unidadDistancia);

        setComposicion(composicion);

        observaciones = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public double getLatitud() {
        return latitud;
    }

    public void setLatitud(double latitud) {

        if (latitud < 0 || latitud > 180) {
            throw new IllegalArgumentException(
                    "La latitud debe estar entre 0 y 180.");
        }

        this.latitud = latitud;
    }

    public String getOrientacionLatitud() {
        return orientacionLatitud;
    }

    public void setOrientacionLatitud(
            String orientacionLatitud) {

        if (!orientacionLatitud.equalsIgnoreCase("Norte") &&
            !orientacionLatitud.equalsIgnoreCase("Sur")) {

            throw new IllegalArgumentException(
                    "Orientación de latitud inválida.");
        }

        this.orientacionLatitud = orientacionLatitud;
    }

    public double getLongitud() {
        return longitud;
    }

    public void setLongitud(double longitud) {

        if (longitud < 0 || longitud > 180) {
            throw new IllegalArgumentException(
                    "La longitud debe estar entre 0 y 180.");
        }

        this.longitud = longitud;
    }

    public String getOrientacionLongitud() {
        return orientacionLongitud;
    }

    public void setOrientacionLongitud(
            String orientacionLongitud) {

        if (!orientacionLongitud.equalsIgnoreCase("Este") &&
            !orientacionLongitud.equalsIgnoreCase("Oeste")) {

            throw new IllegalArgumentException(
                    "Orientación de longitud inválida.");
        }

        this.orientacionLongitud = orientacionLongitud;
    }

    public double getDistancia() {
        return distancia;
    }

    public void setDistancia(double distancia) {

        if (distancia <= 0) {
            throw new IllegalArgumentException(
                    "La distancia debe ser mayor a cero.");
        }

        this.distancia = distancia;
    }

    public String getUnidadDistancia() {
        return unidadDistancia;
    }

    public void setUnidadDistancia(String unidadDistancia) {

        if (!unidadDistancia.equalsIgnoreCase("Años luz") &&
            !unidadDistancia.equalsIgnoreCase("Km/seg")) {

            throw new IllegalArgumentException(
                    "Unidad de distancia inválida.");
        }

        this.unidadDistancia = unidadDistancia;
    }

    public String getComposicion() {
        return composicion;
    }

    public void setComposicion(String composicion) {

        if (!composicion.equalsIgnoreCase("Gases") &&
            !composicion.equalsIgnoreCase("Solidos") &&
            !composicion.equalsIgnoreCase("Liquidos")) {

            throw new IllegalArgumentException(
                    "Composición inválida.");
        }

        this.composicion = composicion;
    }

    public void agregarObservacion(Observacion observacion) {
        observaciones.add(observacion);
    }

    public ArrayList<Observacion> getObservaciones() {
        return observaciones;
    }

    public double calcularDesplazamiento(
            Observacion obs1,
            Observacion obs2) {

        double diferenciaLatitud =
                obs2.getLatitud() - obs1.getLatitud();

        double diferenciaLongitud =
                obs2.getLongitud() - obs1.getLongitud();

        return Math.sqrt(
                Math.pow(diferenciaLatitud, 2) +
                Math.pow(diferenciaLongitud, 2)
        );
    }

    @Override
    public String toString() {

        return "\nNombre: " + nombre +
               "\nLatitud: " + latitud +
               "° " + orientacionLatitud +
               "\nLongitud: " + longitud +
               "° " + orientacionLongitud +
               "\nDistancia: " + distancia +
               " " + unidadDistancia +
               "\nComposición: " + composicion;
    }

}
