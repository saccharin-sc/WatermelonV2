public class Main {
    public static void main(String[] args) {
        LambdaCheck.sayHi("Helloo");
        LambdaCheck calculador = (a, b, c) -> {
            double test = (double)a;
            return test / (double)b - (double)c;
        };

        System.out.println(calculador.calculo(833, 0.5, 231.1));
    }
}
