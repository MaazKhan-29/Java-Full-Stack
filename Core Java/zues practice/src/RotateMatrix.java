import java.util.Arrays;

public class RotateMatrix {
    static void main(String[] args) {
        int[][] matrix = {
                {1, 2, 3}, // Row 0
                {4, 5, 6}, // Row 1
                {7, 8, 9}  // Row 2
        };

        int n=matrix.length;



        for (int i=0;i<n;i++){
            for (int j=i+1;j<n;j++)
            {
                int temp=matrix[i][j];
                matrix[i][j]=matrix[j][i];
                matrix[j][i]=temp;
            }
        }


        for ( int i=0;i<n;i++){
            int left=0;int right=n-1;
            while (left<right)
            {
            int temp=matrix[i][left];
            matrix[i][left]=matrix[i][right];
            matrix[i][right]=temp;
            left++;
            right--;
            }
        }








        for (int i = 0; i < matrix.length; i++) {
            // Inner loop for columns
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println(); // Newline after each row
        }


    }
}
