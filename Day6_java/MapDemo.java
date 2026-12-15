import java.util.HashMap;
import java.util.Map;
public class MapDemo {
    public static void main(String args[]){
        Map<String,Integer> Students=new HashMap<>();
        Students.put("Nishant", 25);
        Students.put("Amey", 30);
        Students.put("Varun", 28);
        Students.put("Sahil", 28);
        System.out.println(Students);
        System.out.println(Students.get(25));
        System.out.println(Students.containsKey(30));
        System.out.println(Students.size());
        for(Map.Entry<String,Integer> entry: Students.entrySet()){
            System.out.println(entry.getKey()+" : "+entry.getValue());
        }
    }
}
