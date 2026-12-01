import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {
        LinkedList<String> listaDeTareas = new LinkedList<>();

        listaDeTareas.add("Leer la Odisea de Homero");
        listaDeTareas.add("Meterse en camisas de once baras");
        listaDeTareas.add("Fregar");
        listaDeTareas.add("Estudiar");
        listaDeTareas.add("Ir a clase");

        listaDeTareas.push("URGENTE: Ir al hospital");

        System.out.println(listaDeTareas.getFirst() + " " + listaDeTareas.getLast());

        listaDeTareas.pop();

        listaDeTareas.remove("Fregar");

        if (listaDeTareas.contains("Ir a clase")) {
            System.out.println("Found task Ir a clase at " + listaDeTareas.indexOf("Ir a clase"));
        } else {
            System.out.println("Not found."); 
        }

        System.out.println("Tasks remaining: " + listaDeTareas.size());

        // Me salto el ultimo porque obviamente creo que ya lo entiendo.
    }
}