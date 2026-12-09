import java.util.*;
public class q13 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter array size");
        int size=sc.nextInt();
        int arr[]=new int[size];
        System.out.println("Enter array data:");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        int count1=0;
        int count2=0;
        System.out.println("array data:");
        for(int i=0;i<size;i++){
            if(arr[i]%2==0  ){
                 System.out.println(arr[i]);  
                 count1++;
            }
            else {
                   System.out.println(arr[i]);
                   count2++;
            }
           
        }
       System.out.println("number of even elements:"+count1);
       System.out.println("number of odd elements:"+count2);
    }
}
