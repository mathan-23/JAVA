import java.util.Scanner;

public class Strong {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int cols = sc.nextInt();

        int[][] mat = new int[rows][cols];

       
        System.out.println("Enter matrix elements:");
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                mat[i][j] = sc.nextInt();

        int count = 0; 

       
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                int val = mat[i][j];
                boolean isStrongest = true;

                if (i > 0 && j > 0 && mat[i - 1][j - 1] >= val)
                    isStrongest = false;
                
                else if (i > 0 && mat[i - 1][j] >= val)
                    isStrongest = false;
                else if (i > 0 && j < cols - 1 && mat[i - 1][j + 1] >= val)
                    isStrongest = false;
                else if (j > 0 && mat[i][j - 1] >= val)
                    isStrongest = false;
            
                else if (j < cols - 1 && mat[i][j + 1] >= val)
                    isStrongest = false;
            
                else if (i < rows - 1 && j > 0 && mat[i + 1][j - 1] >= val)
                    isStrongest = false;
                
                else if (i < rows - 1 && mat[i + 1][j] >= val)
                    isStrongest = false;
                else if (i < rows - 1 && j < cols - 1 && mat[i + 1][j + 1] >= val)
                    isStrongest = false;

                if (isStrongest)
                    count++;
            }
        }

        System.out.println(count);
    }
}
