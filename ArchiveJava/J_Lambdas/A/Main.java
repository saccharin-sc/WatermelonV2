public class Main {
    public static void main(String[] args) {
        Verificador a = (numero) -> numero % 2 == 0;
        Verificador b = (numero) -> numero > 0;
        Verificador c = (numero) -> numero > 100;

        System.out.println(a.verificar(98));
        System.out.println(b.verificar(-834));
        System.out.println(c.verificar(93823));
    }
}
