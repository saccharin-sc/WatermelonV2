// NumberCalculator.java

package made;

public class NumberCalculator<T extends Number> {
    private T number;

    public NumberCalculator(T number){
        this.number = number;
    }

    public double getDoubleValue(){
        return this.number.doubleValue();
    }

    public int getIntValue(){
        return this.number.intValue();
    }
}
