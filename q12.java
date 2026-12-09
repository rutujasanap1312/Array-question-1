import java.util.*;

public class q12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size1:");
        int size1 = sc.nextInt();

        int arr[] = new int[size1];
        System.out.println("Enter first array:");
        for (int i = 0; i < size1; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter array size2:");
        int size2 = sc.nextInt();

        int arr2[] = new int[size2];
        System.out.println("Enter second array:");
        for (int j = 0; j < size2; j++) {
            arr2[j] = sc.nextInt();
        }
        System.out.println("common arrays:");
            for(int i=0;i<size1;i++){
                for(int j=0;j<size2;j++){
                    if(arr[i]==arr2[j]){
                        System.out.println(arr[i]);
                    }
                }  
            }

            sc.close();
        }
    }

