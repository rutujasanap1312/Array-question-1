import java.util.*;

public class q15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size1:");
        int size1 = sc.nextInt();
        int arr1[] = new int[size1];
        System.out.println("Enter array data:");
        for (int i = 0; i < size1; i++) {
            arr1[i] = sc.nextInt();
        }
        System.out.println("Enter array size1:");
        int size2 = sc.nextInt();
        int arr2[] = new int[size2];
        System.out.println("Enter array data:");
        for (int j = 0; j < size2; j++) {
            arr2[j] = sc.nextInt();
        }
        int merged[]=new int[size1+size2];
        for(int i=0;i<size1;i++){
            merged[i]=arr1[i];
        }
        for(int j=0;j<size2;j++){
            merged[size1+j]=arr2[j];
        }
       System.out.println("merged two arrays");
       for(int i=0;i<size1+size2;i++){
        System.out.println(merged[i]);
       }
       sc.close();
    }
}
