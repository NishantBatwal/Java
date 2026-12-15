public class Methodoverloading {
      public static void main(String[] args){
        int sum = 0;

        OverloadMethod obj = new OverloadMethod();

        sum = obj.addition(10, 20);
        System.out.println(sum);
      }

    }
class OverloadMethod{
    int addition(int a, int b){
        return a+b;
    }
    int addition(int a, int b, int c){
        return a+b+c;
    }
    double addition(float a, float b, float c, float d){
        return a+b+c+d;
    }
}