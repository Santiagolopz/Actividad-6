package ObservatorioAstronomico;

public class Observacion {
	private String mes;

    private double latitud;
    private double longitud;

    public Observacion(String mes,
                       double latitud,
                       double longitud) {

        setMes(mes);
        setLatitud(latitud);
        setLongitud(longitud);
    }

    public String getMes() {
        return mes;
    }

    public void setMes(String mes) {

        if (!mes.equalsIgnoreCase("Enero") &&
            !mes.equalsIgnoreCase("Febrero") &&
            !mes.equalsIgnoreCase("Marzo") &&
            !mes.equalsIgnoreCase("Abril") &&
            !mes.equalsIgnoreCase("Mayo") &&
            !mes.equalsIgnoreCase("Junio") &&
            !mes.equalsIgnoreCase("Julio") &&
            !mes.equalsIgnoreCase("Agosto") &&
            !mes.equalsIgnoreCase("Septiembre") &&
            !mes.equalsIgnoreCase("Octubre") &&
            !mes.equalsIgnoreCase("Noviembre") &&
            !mes.equalsIgnoreCase("Diciembre")) {

            throw new IllegalArgumentException(
                    "Mes inválido.");
        }

        this.mes = mes;
    }

    public double getLatitud() {
        return latitud;
    }

    public void setLatitud(double latitud) {

        if (latitud < 0 || latitud > 180) {

            throw new IllegalArgumentException(
                    "Latitud inválida.");
        }

        this.latitud = latitud;
    }

    public double getLongitud() {
        return longitud;
    }

    public void setLongitud(double longitud) {

        if (longitud < 0 || longitud > 180) {

            throw new IllegalArgumentException(
                    "Longitud inválida.");
        }

        this.longitud = longitud;
    }

    @Override
    public String toString() {

        return "\nMes: " + mes +
               "\nLatitud: " + latitud +
               "\nLongitud: " + longitud;
    }

}
