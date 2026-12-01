@FunctionalInterface

public interface OperacionMatematica {
    public default void info() {
        System.out.println("Se está haciendo una operación.");
    }

    public static void hi() {
        System.out.println("Esta es una interfaz funcional.");
    };

    public int calcular(int a, int b);

}