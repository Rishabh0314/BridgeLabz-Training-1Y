import java.util.Scanner;
class MDarray{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        // int arr2[][]={{1,2,3},{4,5,6},{7,8,9}};
        // int row=arr2.length;
        // int col=arr2.length;
        System.out.println("enter the row");
        int r=in.nextInt();
        System.out.println("enter the column");
        int c=in.nextInt();
        int ar[][]= new int [r][c];
        System.out.println("Enter the elments");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                ar[i][j]= in.nextInt();
            }
            
        }
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                System.err.print(ar[i][j]+" ");
            }
            System.err.println("");
        }
    }
}