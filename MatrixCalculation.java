import java.util.Scanner;

public class MatrixTotal {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of matrix: ");
        int n = sc.nextInt();

        int mat[][] = new int[n][n];

        System.out.println("Input the matrix numbers:");

        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                mat[r][c] = sc.nextInt();
            }
        }

        // Sum of rows
        for (int r = 0; r < n; r++) {
            int sumRow = 0;
            for (int c = 0; c < n; c++) {
                sumRow += mat[r][c];
            }
            System.out.println("Total of row " + r + " is " + sumRow);
        }

        // Sum of columns
        for (int c = 0; c < n; c++) {
            int sumCol = 0;
            for (int r = 0; r < n; r++) {
                sumCol += mat[r][c];
            }
            System.out.println("Total of column " + c + " is " + sumCol);
        }

        int mainDiag = 0;
        int secDiag = 0;

        for (int i = 0; i < n; i++) {
            mainDiag += mat[i][i];
            secDiag += mat[i][n - i - 1];
        }

        System.out.println("Main diagonal total = " + mainDiag);
        System.out.println("Secondary diagonal total = " + secDiag);

        sc.close();
    }
}