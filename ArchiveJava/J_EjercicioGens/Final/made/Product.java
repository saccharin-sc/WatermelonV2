// Product.java

package made;

public class Product implements Comparable<Product> {
    private String name;
    private double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    @Override 
    public String toString(){
        return this.name + " : " + this.price;
    }

    @Override 
    public int compareTo(Product B){
        return Integer.compare((int)this.getPrice(), (int)B.getPrice());
    }
}