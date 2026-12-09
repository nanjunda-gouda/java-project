package experiment1;


    import java.util.Scanner;
	public class MatrixAddition {
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);

	        System.out.print("Enter the order N of the square matrices (N x N): ");
	        int n = scanner.nextInt();

	        int[][] firstMatrix = new int[n][n];
	        int[][] secondMatrix = new int[n][n];
	        int[][] sumMatrix = new int[n][n];

	        System.out.println("Enter elements of the first matrix:");
	        for (int i = 0; i < n; i++) {
	            for (int j = 0; j < n; j++) {
	                firstMatrix[i][j] = scanner.nextInt();
	            }
	        }

	        System.out.println("Enter elements of the second matrix:");
	        for (int i = 0; i < n; i++) {
	            for (int j = 0; j < n; j++) {
	                secondMatrix[i][j] = scanner.nextInt();
	            }
	        }

	        for (int i = 0; i < n; i++) {
	            for (int j = 0; j < n; j++) {
	                sumMatrix[i][j] = firstMatrix[i][j] + secondMatrix[i][j];
	            }
	        }

	        System.out.println("Resultant Matrix after Addition:");
	        for (int i = 0; i < n; i++) {
	            for (int j = 0; j < n; j++) {
	                System.out.print(sumMatrix[i][j] + "\t");
	            }
	            System.out.println();
	        }

	        scanner.close();
	    }
	}