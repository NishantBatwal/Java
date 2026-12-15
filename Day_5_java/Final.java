public class Final {
    public static void main(String args[]){
        try{
            System.out.println("Opening opertation");
            int ans=10/2;
            System.out.println(ans);
        }catch(ArithmeticException e){
            System.out.println("Calculation failed");
        }finally{
            System.out.println("Cleanup step");
    }
    
}
}