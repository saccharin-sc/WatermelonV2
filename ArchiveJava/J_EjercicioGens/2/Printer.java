// Printer.java

public class Printer {
    public <T> void printElement(T element) {
        System.out.println(element);
    }

    public <T> void printArray(T[] array){
        for (T element : array) {
            System.out.println(element);
        }
    }
}
