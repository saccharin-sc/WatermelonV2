@FunctionalInterface 

public interface LambdaCheck {
    public double calculo(double a, double b, double c);

    public static void sayHi(String greeting){
        System.out.println(greeting);
    }

    public default String getInfo() {
        return "This is A test for lambda expressions." ;
    }

}
