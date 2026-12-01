import interfaces.*;

public class Main {

    public static void main(String[] args) {
        Generador a = () -> "Hola";
        Transformador b = (num) -> num * 2;
        Transformador c = (num) -> {
            System.out.println("""
                    El transformador C
                    realiza el cuadrado de un número""");
            return Math.powExact(num, 2);
        };
        Comparador d = (glv, glb) -> {
            if (glv > glb) {
                return glv;
            } else if (glb > glv) {
                return glb;
            } else {
                return 1;
            }
        };
        Accion e = (mens) -> System.out.println(mens);
        Accion f = (mens) -> {
            System.out.println(mens);
            for (int i = 0; i < 10; i++) {
                System.out.println(mens + " " + i);
            }
        };

        System.out.println((a.generar()));
        System.out.println((b.transformar(23)));
        System.out.println((c.transformar(23201)));
        System.out.println((d.comparar(923, 11)));
        e.ejecutar("Hola");
        f.ejecutar("Ohmmm");

    }
}