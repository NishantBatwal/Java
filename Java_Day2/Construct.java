public class Construct 
{
    int id;
    String name;
    public Construct(int i,String n){
        id=i;
        name=n;
    }
    public void display(){
        System.out.println(id+" "+name);
    }
    public static void main(String args[]){
        Construct s1=new Construct(111,"Karan");
        Construct s2=new Construct(222,"Aryan");
        s1.display();
        s2.display();
    }
    
}