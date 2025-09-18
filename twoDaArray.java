import java.util.Scanner;


public class twoDaArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        System.out.println("Enter Number of rows : ");
        int rows =sc.nextInt();
        
        System.out.println("Enter Number of columns: ");
        int column = sc.nextInt();


        int[][] arr =new int [rows][column];

        System.out.println("Enter "+(rows * column)+"  integers :");
        for(int i=0;i<rows;i++){
            for (int j=0;j<column;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        System.out.println("2D Array is  :");
        for (int i=0;i<rows;i++){
            for (int j=0;j<column;j++){
                System.out.println(arr[i][j]+ " ");

            }
              System.out.println();
    }
    sc.close();
}
    
}
