import java.util.*;

public class q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int arr[] = new int[5];
        System.out.println("Enter array data");
        for (int i = 0; i < 5; i++) {
            arr[i] = sc.nextInt();

        }
        System.out.println("array data");
        for (int i = 0; i < 5; i++) {
            System.out.println(arr[i]);
        }
         sc.close();
    }
}
