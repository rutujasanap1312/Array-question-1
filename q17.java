import java.util.*;
public class q17 {
     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter array size");
        int size=sc.nextInt();
        int arr[]=new int[size];
        System.out.println("Enter array data:");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("array after removing duplicate:");
        for(int i=0;i<size;i++){
            boolean duplicate=false;
        
        for(int j=0;j<i;j++){
            if(arr[i]==arr[j]){
                  duplicate =true;
                  break;
            }

        }
        if(!duplicate){
            System.out.println(arr[i]);
        }
    }
    }
}
