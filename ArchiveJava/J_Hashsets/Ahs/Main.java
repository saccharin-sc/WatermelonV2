import java.util.HashSet;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        HashSet<String> alumnosUnicos = new HashSet<>();
        TreeSet<String> alumnosOrdenados = new TreeSet<>();

        for (int i = 0; i < 10; i++) {
            alumnosUnicos.add("Alumno " + i);
            alumnosOrdenados.add("Alumno " + i);
            alumnosOrdenados.add("Alumno " + i);
        }

        System.out.println(alumnosUnicos);
        System.out.println(alumnosOrdenados);

        if (alumnosUnicos.contains("Alumno n")) {
            System.out.println("Existe.");
        } else {
            System.out.println("No existe ese alumno.");
        }

        if (alumnosOrdenados.contains("Alumno 2")) {
            System.out.println("Existe.");
        } else {
            System.out.println("No existe ese alumno.");
        }

        alumnosOrdenados.remove("Alumno 7");
        alumnosUnicos.remove("Alumno 3");

        System.out.println(alumnosOrdenados.size() +
                "   " + alumnosUnicos.size());

        System.out.println(alumnosOrdenados.add("Alumno 1"));

        for (String string : alumnosUnicos) {
            System.out.println(string);
        }

        for (String string : alumnosOrdenados) {
            System.out.println(string);
        }

    }
}
