//Write a program to print even and odd number from 1 to 1000
public class EvenOdd {
    public static void main(String args[]){
        System.out.println("Even numbers from 1 to 1000:");
        for(int i=2; i<=1000; i++){
            if(i%2==0){
                System.out.println("Even numbers");
                System.out.println(i);
            }
            else{
                System.out.println("Odd numbers");
                System.out.println(i);
            }
        }
       
}
}
