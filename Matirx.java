import java.util.*;

public class Matirx {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the element of matix 1 : ");

        int a [][] = new int[3][3];
        int b [][] = new int[3][3];
        int sum [][] = new int[3][3];


        for(int i =0; i<=2; i++){
            for(int j = 0; j<=2; j++){
                a[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter the elements of matrix 2 :");

        for(int i =0; i<=2; i++){
            for(int j =0; j<=2; j++){
                b[i][j]= sc.nextInt();

            }
        }

        for(int i =0; i<=2; i++){
            for(int j=0;j<=2; j++){
                sum[i][j]=a[i][j] + b[i][j];
            }
        }

        System.out.println("Sum of the matrix :");


        for(int i =0; i<=2; i++){
            for(int j =0; j<=2;j++ ){
                System.out.print(sum[i][j] + " ");
                
            }
            System.out.println();
        }
    }
}
