import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
public class ListDemo {
    public static void main(String args[]){
        List<String> name=new ArrayList<>();
        name.add("John");
        name.add("David");
        name.add("Smith");
        System.out.println(name);
        System.out.println("first: "+name.get(0));
        System.out.println("Size: "+name.size());
        name.set(1,"Nishant");
        name.remove("Smith");
        System.out.println(name);
        System.out.println("has David"+name.contains("David"));
    }
}
