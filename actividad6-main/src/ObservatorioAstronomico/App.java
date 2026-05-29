package ObservatorioAstronomico;
import java.util.ArrayList;

public class App {
	public static void main(String[] args) {

        ArrayList<CuerpoCeleste> cuerpos =
                new ArrayList<>();

        ArrayList<Observacion> observaciones =
                new ArrayList<>();

        try {

            CuerpoCeleste cuerpo1 =
                    new CuerpoCeleste(
                            "XS-1254-B",
                            120,
                            "Norte",
                            80,
                            "Este",
                            1344,
                            "Años luz",
                            "Gases"
                    );

            cuerpos.add(cuerpo1);

            Observacion obs1 =
                    new Observacion(
                            "Enero",
                            120,
                            80
                    );

            Observacion obs2 =
                    new Observacion(
                            "Marzo",
                            125,
                            84
                    );

            observaciones.add(obs1);
            observaciones.add(obs2);

            cuerpo1.agregarObservacion(obs1);
            cuerpo1.agregarObservacion(obs2);

            for (CuerpoCeleste c : cuerpos) {

                System.out.println(c);

                for (Observacion o :
                        c.getObservaciones()) {

                    System.out.println(o);
                }
            }

            double desplazamiento =
                    cuerpo1.calcularDesplazamiento(
                            obs1,
                            obs2
                    );

            System.out.println(
                    "\nDesplazamiento entre observaciones: "
                    + desplazamiento);

        } catch (IllegalArgumentException e) {

            System.out.println(
                    "Hay un error: " + e.getMessage());

        } catch (Exception e) {

            System.out.println(
                    "Ocurrió un error inesperado.");
        }
	}

}
