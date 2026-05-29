package EmpresaAgricola;
import java.util.ArrayList;

public class App {
	public static void main(String[] args) {

        ArrayList<Fruta> frutas = new ArrayList<>();
        ArrayList<Periodo> periodos = new ArrayList<>();

        try {

            Fruta fruta1 = new Fruta(
                    "Mango",
                    5,
                    8,
                    1200,
                    1440
            );

            Fruta fruta2 = new Fruta(
                    "Naranja",
                    3.5,
                    6,
                    900,
                    1080
            );

            frutas.add(fruta1);
            frutas.add(fruta2);

            Periodo p1 = new Periodo(
                    1,
                    3,
                    50
            );

            Periodo p2 = new Periodo(
                    2,
                    5,
                    70
            );

            Periodo p3 = new Periodo(
                    1,
                    2,
                    40
            );

            periodos.add(p1);
            periodos.add(p2);
            periodos.add(p3);

            fruta1.agregarPeriodo(p1);
            fruta1.agregarPeriodo(p2);

            fruta2.agregarPeriodo(p3);

            System.out.println("LISTA DE FRUTAS");

            for (Fruta f : frutas) {

                System.out.println(f);

                for (Periodo p : f.getPeriodos()) {

                    System.out.println(p);

                    System.out.println(
                            "Costo total del periodo: $" +
                            f.calcularCostoTotalPeriodo(p));

                    System.out.println(
                            "Ganancia estimada: $" +
                            f.calcularGananciaPeriodo(p));
                }
            }

            System.out.println(
                    "\nEl segundo periodo de Mango ha sido eliminado\n");

            fruta1.eliminarPeriodo(2);

            System.out.println(fruta1);

            for (Periodo p : fruta1.getPeriodos()) {
                System.out.println(p);
            }

        } catch (IllegalArgumentException e) {

            System.out.println(
                    "ERROR: " + e.getMessage());

        } catch (Exception e) {

            System.out.println(
                    "Ocurrió un error inesperado.");
        }
	}

}
