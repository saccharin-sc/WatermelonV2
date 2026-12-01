package made;

public class NumberBox <T extends Number>{
    private T atribute;

    public NumberBox(T atribute){
        this.atribute = atribute;
    }

    public double getDoubleValue(){
        return (double)atribute;
    }

    public T getAtribute() {
        return atribute;
    }
}