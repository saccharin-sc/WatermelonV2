import java.util.List;

public class Remaker {
    public static <T> void transfer(List<T> from, List<? super T> to){
        for (int i = 0; i < from.size(); i++) {
            System.out.println(from.get(i));
        }
    }
}
