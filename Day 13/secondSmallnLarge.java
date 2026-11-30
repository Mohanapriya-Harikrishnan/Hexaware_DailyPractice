import java.util.*;
class secondsmallnLarge{
    public static void main(String[] args){
        int[] arr={10,5,20,8,15,2};
        int max=arr[0];
        int min=arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
            if(arr[i]<min){
                min=arr[i];
            }
            int secondMax=Integer.MIN_VALUE;
            int secondMin=Integer.MAX_VALUE;
            for(int i=0;i<arr.length;i++){
                if(arr[i]!=max&&arr[i]>secondMax)
                    secondMax=arr[i];
            }
            System.out.println("Second Largest: "+secondMax);
            System.out.println("Second smallest : "+secondMin);
        }
    }
}