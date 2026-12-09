import java.util.*;
public class q14 {
     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter arry size:");
        int size=sc.nextInt();
        int arr[]=new int[size];
        System.out.println("Enter array data:");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        int sum1=0;
        int sum2=0;
        System.out.println("array data");
        for(int i=0;i<size;i++){
              if(arr[i]%2==0){
                  sum1=sum1+arr[i];
              }
              else{
                  sum2=sum2+arr[i];
              }
        }
        System.out.println("Even numbers sum:"+sum1);
        System.out.println("odd numbers sum:"+sum2);
     }
}
