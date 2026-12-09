
import java.util.*;

public class q25a {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter rows and column:");
        int rows = sc.nextInt();
        int column = sc.nextInt();
        int arr[][] = new int[rows][column];
        int num = 10;
        for (int i = 0; i < rows; i++) {

            for (int j = 0; j < column; j++) {
                arr[i][j] = num;

                num = num + 10;

            }
        }
        System.out.println("output");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < column; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
