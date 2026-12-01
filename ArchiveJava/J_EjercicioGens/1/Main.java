// Main.java

public class Main{
    public static void main(String[] args) {
        Container<String> a = new Container<>("Jose Carlos");
        Container<Integer> b = new Container<>(203203);
        Container<Double> c = new Container<Double>(913.2983);

        System.out.println(a.getContent());
        System.out.println(b.getContent());
        System.out.println(c.getContent());

        a.setContent("Jebedías");
        b.setContent(98);
        c.setContent(1.3);
        
    }
}