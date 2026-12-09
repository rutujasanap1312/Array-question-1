import java.util.*;

public class q28 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter rows and column:");
        int rows = sc.nextInt();
        int column = sc.nextInt();
        int arr[][] = new int[rows][column];
        System.out.println("Enter value of n:");
        int n = sc.nextInt();
        int num = n;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < column; j++) {
                arr[i][j] = num;
                if (num == n) {
                    num = n * 4 + 1;

                } else {
                    num += 10;
                    ;
                }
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
