import java.util.Scanner;
class MatrixM {
    public static void main(String[] args) {
     Scanner mat = new Scanner(System.in);
    System.out.println("Enter number of rows of Matrix A:");
        int r1 = mat.nextInt();
     System.out.println("Enter number of columns of Matrix A:");
        int c1 = mat.nextInt();
     System.out.println("Enter number of rows of Matrix B:");
        int r2 = mat.nextInt();
     System.out.println("Enter number of columns of Matrix B:");
        int c2 = mat.nextInt();
     if (c1 != r2) {
            System.out.println("Matrix multiplication not possible");
            return;
     }
      int[][] a = new int[r1][c1];
      int[][] b = new int[r2][c2];
      int[][] c = new int[r1][c2];
      System.out.println("Enter elements of Matrix A:");
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c1; j++) {
                a[i][j] = mat.nextInt();
            }
        } 
      System.out.println("Enter elements of Matrix B:");
        for (int i = 0; i < r2; i++) {
            for (int j = 0; j < c2; j++) {
                b[i][j] = mat.nextInt();
            }
        }
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c2; j++) {
                for (int k = 0; k < c1; k++) {
                    c[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        System.out.println("Product of the matrices:");
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c2; j++) {
                System.out.print(c[i][j] + " ");
            }
            System.out.println();
        }

        mat.close();
    }
}