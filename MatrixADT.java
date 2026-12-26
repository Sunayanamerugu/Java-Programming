import java.util.Scanner;
class Matrix {
    private int rows, cols;
    private int[][] mat;
    public Matrix(int r, int c) {      
        rows = r;
        cols = c;
        mat = new int[rows][cols];
    }
    public void read(Scanner sc) {      
        try {
            System.out.println("Enter matrix elements:");
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    mat[i][j] = sc.nextInt();
                }
            }
        } catch (Exception e) {
            System.out.println("Invalid input! Please enter integers only.");
        }
    }
    public void print() {                  
        System.out.println("Matrix:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }
    }
    public Matrix add(Matrix m) throws Exception {      
        if (this.rows != m.rows || this.cols != m.cols) {
            throw new Exception("Matrix addition not possible (dimension mismatch)");
        }

        Matrix result = new Matrix(rows, cols);

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result.mat[i][j] = this.mat[i][j] + m.mat[i][j];
            }
        }

        return result;
    }
    public Matrix multiply(Matrix m) throws Exception {    
        if (this.cols != m.rows) {
            throw new Exception("Matrix multiplication not possible (invalid dimensions)");
        }

        Matrix result = new Matrix(this.rows, m.cols);

        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < m.cols; j++) {
                for (int k = 0; k < this.cols; k++) {
                    result.mat[i][j] += this.mat[i][k] * m.mat[k][j];
                }
            }
        }
        return result;
    }
}
public class MatrixADT {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter rows and columns of first matrix: ");
            int r1 = sc.nextInt();
            int c1 = sc.nextInt();

            System.out.print("Enter rows and columns of second matrix: ");
            int r2 = sc.nextInt();
            int c2 = sc.nextInt();

            Matrix m1 = new Matrix(r1, c1);
            Matrix m2 = new Matrix(r2, c2);

            System.out.println("Enter first matrix:");
            m1.read(sc);

            System.out.println("Enter second matrix:");
            m2.read(sc);

            System.out.println("First Matrix:");
            m1.print();

            System.out.println("Second Matrix:");
            m2.print();
            try {
                Matrix sum = m1.add(m2);
                System.out.println("Addition Result:");
                sum.print();
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
            try {
                Matrix product = m1.multiply(m2);
                System.out.println("Multiplication Result:");
                product.print();
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

        } catch (Exception e) {
            System.out.println("Invalid input! Please enter correct values.");
        } finally {
            sc.close(); 
        }
    }
}

