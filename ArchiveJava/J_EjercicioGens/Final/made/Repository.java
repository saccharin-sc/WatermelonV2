// Repository.java

package made;

import java.util.List;

public class Repository <T> {
    private List<T> elements;

    public Repository(List<T> elements){
        this.elements = elements;
    }

    public void add(T element){
        elements.add(element);
    }

    public T get(int index){
        return elements.get(0);
    }

    public List<T> getAll(){
        return elements;
    }

    public void displayAll(){
        System.out.println("ELEMENTS: " + elements.toString().replace("[", "").replace("]", ""));
    }
}
