import java .util.*;
public class matrix{
    public static void main(String args[]){
        int matrix[][] = new int[4][4];
        Scanner sc = new Scanner(System.in);
        int n = 3;
        int m = 3;
        System.out.println("Enter the element to store a matrix :");
        for(int i=0; i<n;i++){
            for(int j=0;j<m;j++){
                matrix[i][j] = sc.nextInt();
            }
        }
        for(int i=0; i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print(matrix[i][j]);
            }
            System.out.println();
        }
           
           
    }
}    