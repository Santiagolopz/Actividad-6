package FabricaDeRopa;
import java.util.ArrayList;

public class App {
	public static void main(String[] args) {

        ArrayList<Prenda> prendas = new ArrayList<>();
        ArrayList<Lote> lotes = new ArrayList<>();

        try {

            Prenda p1 = new Prenda(
                    "Camisa PUMA ",
                    "Algodón",
                    250,
                    "Masculino",
                    "Primavera",
                    300
            );

            Prenda p2 = new Prenda(
                    "Blusa Adidas",
                    "Algodón",
                    320,
                    "Femenino",
                    "Verano",
                    400
            );

            prendas.add(p1);
            prendas.add(p2);

            Lote l1 = new Lote(
                    101,
                    100,
                    "06 de Mayo del 2026",
                    p1
            );

            Lote l2 = new Lote(
                    102,
                    200,
                    "06 de Mayo del 2026",
                    p2
            );

            lotes.add(l1);
            lotes.add(l2);

            System.out.println("Prendas enlistadas:");
            for (Prenda p : prendas) {
                System.out.println(p);
            }

            System.out.println("\nLista de lotes");
            for (Lote l : lotes) {
                System.out.println(l);
            }

        } catch (IllegalArgumentException e) {

            System.out.println("Hay un error: " + e.getMessage());

        } catch (Exception e) {

            System.out.println("Ocurrió un error inesperado.");
        }


}
}