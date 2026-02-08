import java.util.Arrays;
import java.util.Scanner;
class Length{
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
            System.out.print("Enter the size of array: ");
            int size=input.nextInt();
            int[] arr=new int[size];
            System.out.println("Enter the elements of array: ");
            for(int i=0;i<size;i++){
                arr[i]=input.nextInt();
            }
            System.out.println("length of the array " + arr.length);
            System.out.println("elements of the array are " + Arrays.toString(arr));


    }
}
