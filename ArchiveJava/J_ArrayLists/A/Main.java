import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> miLista = new ArrayList<>();

        for (int i = 0; i < 5; i++) {
            miLista.add("Alumno número " + (i + 1));
        }

        System.out.println(miLista);

        miLista.add(2, "Alumno de intercambio");

        miLista.set(0, "Alumno 1 2.0");

        miLista.remove("Alumno número 4");

        if (miLista.contains("Alumno 10")) {
            System.out.println("Found Alumno 10 at " + miLista.indexOf("Alumno 10"));
        } else {
            System.out.println("Couldn't find Alumno 10.");
        }

        System.out.println(miLista.size());

        for (String string : miLista) {
            System.out.println(string);
        }
    }
}