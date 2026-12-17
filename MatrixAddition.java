
// Name: Hala Awad, ID: 0621038, Email: hhawad@cn.edu

import java.util.Scanner;

public class MatrixAddition {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);


        final int SIZE = 3;


        double[][] matrix1 = new double[SIZE][SIZE];
        double[][] matrix2 = new double[SIZE][SIZE];


        System.out.print("Enter matrix1: ");
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                matrix1[i][j] = input.nextDouble();
            }
        }


        System.out.print("Enter matrix2: ");
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                matrix2[i][j] = input.nextDouble();
            }
        }


        double[][] resultMatrix = addMatrix(matrix1, matrix2);


        System.out.println("The addition of the matrices is: ");
        printMatrix(matrix1);
        System.out.print(" + ");
        printMatrix(matrix2);
        System.out.print(" = ");
        printMatrix(resultMatrix);
    }


    public static double[][] addMatrix(double[][] a, double[][] b) {
        int rows = a.length;
        int cols = a[0].length;
        double[][] result = new double[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = a[i][j] + b[i][j];
            }
        }

        return result;
    }


    public static void printMatrix(double[][] matrix) {
        for (double[] row : matrix) {
            for (double value : row) {
                System.out.printf("%.1f ", value);
            }
            System.out.println();
        }
    }
}
