import java.util.*;
public class q16 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter array size:");
        int size=sc.nextInt();
        int arr[]=new int[size];
        System.out.println("Enter array data:");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter remove element:");
         int element=sc.nextInt();

         int newArr[]=new int[size-1];
         int j=0;
         for(int i=0;i<size;i++){
            if(arr[i]!=element){
                  newArr[j]=arr[i];
                  j++;
            }
         }
         System.out.println("after removing array elements:");
         for(int i=0;i<newArr.length;i++){
            System.out.println(newArr[i]);
         }
    }
}
