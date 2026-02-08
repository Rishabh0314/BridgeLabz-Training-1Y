
import java.util.Arrays;
import java.util.Scanner;

class FizzBuzz{
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("enter a number");
        int n=input.nextInt();
        if(n<0){
            System.out.println("invalid");
            
        }
       
       String result[]=new String[n];
        for (int i=0; i<n;i++) {
            if (i%3==0 && i%5==0) {
                result[i]="Fizzbuzz";
                
            }
            else if (i%3==0) {
            result[i]="fizz";
                
            }
            else if (i%5==0) {
                result[i]="Buzz";
                
            }
            else {
                result[i]=String.valueOf(i);
            }
            
        }
        System.out.println(Arrays.toString(result));
    
    }
}
