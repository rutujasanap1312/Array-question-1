
import java.util.*;

public class q32 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter rows:");
        int rows = sc.nextInt();
        int arr[] = new int[rows];
        System.out.println("Enter a array data:");
        for (int i = 0; i < rows; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Even numbers:");
        for (int i = 0; i < rows; i++) {
            if (arr[i] % 2 == 1) {
                System.out.print(arr[i] + "");
            }
            System.out.println();
        }
    }
}
