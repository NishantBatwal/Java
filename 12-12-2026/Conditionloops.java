public class Conditionloops {
    public static void main(String args[]){
        int attendance=74;
        if(attendance>=75){
            System.out.println("Eligible");
        }
        else{
            System.out.println("Not eligible");
        }
        for(int i=1;i<=5;i++){
            System.out.println("iteration"+i);
        }
        int attempts=0;
        while(attempts<3){
            System.out.println("attempts"+(attempts+1));
            attempts++;
        }
    }
}
