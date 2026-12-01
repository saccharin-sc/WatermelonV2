// Container.java

public class Container <T> {
    private T content;

    public Container(T content){
        this.content = content;
    }

    public void Display(){
        System.out.println(content);
    }

    public T getContent() {
        return content;
    }

    public void setContent(T content) {
        this.content = content;
    }
}
