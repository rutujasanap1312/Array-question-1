import java.util.*;
public class q9 {
     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter array size:");
        int size=sc.nextInt();
        int arr[]=new int[size];
        System.out.println("enter array data:");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("strong numbers:");
        for(int i=0;i<size;i++){
             int num=arr[i];
             int original=num;
             int sum=0;
             while(num>0){
                int digit=num%10;
                int fact=1;
                

                for(int j=1;j<=digit;j++){
                    fact=fact*j;

                }
                sum=sum+fact;
                num=num/10;
             }
             if(sum==original){
                System.out.println(arr[i]);
             }
        }
        sc.close();
     }
}
