import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Iteratorex {
    public static void main(String args[]) {

        List<String> name = new ArrayList<>();

        name.add("Nishant");
        name.add("Amey");

        Iterator<String> it = name.iterator();

        while (it.hasNext()) {
            String names = it.next();
            System.out.println(names);
        }
    }
}