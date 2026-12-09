import java.util.*;

public class q22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size1:");
        int size1 = sc.nextInt();
        int size2 = sc.nextInt();
        int arr[][] = new int[size1][size2];
        System.out.println("Enter array data");
        for (int i = 0; i < size1; i++) {
            for (int j = 0; j < size2; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        System.out.println("output");
        for (int i = 0; i < size1; i++) {
            for (int j = 0; j < size2; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
