import java.util.HashSet;
import java.util.Set;

public class SetDemo {
    public static void main(String args[]){
        Set<String> courses=new HashSet<>();
        System.out.println(courses.add("Java"));
        System.out.println(courses.add("Python"));
        System.out.println(courses.add("SQL"));
        System.out.println("Set: "+courses);
        System.out.println("Contains Java: "+courses.contains("Java"));
        System.out.println("Count: "+courses.size());
        
    }
}
