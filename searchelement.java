public class searchelement {
    public static void main(String args[]){
        int arr[]={1,2,3,4,5};
        int num=3;
        boolean found=false;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==num){
                found=true;
                break;
            }
        }
        if(found){
            System.out.println("Element found in the array");
        }
        else{
            System.out.println("Element not found in the array");
        }
    }
}
