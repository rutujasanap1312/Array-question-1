import java.util.*;
public class q18 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter array size:");
        int size=sc.nextInt();
        int arr[]=new int[size];
        System.out.println("Enter array data");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("armstrong numbers:");
        for(int i=0;i<size;i++){
            int num=arr[i];
            int original=num;
            int sum=0;
            while(num>0){
                int digit=num%10;
                sum=sum+(digit*digit*digit);
                num=num/10;
            }
            if(sum==original){
                System.out.println(original);
            }
        }
    }
}
