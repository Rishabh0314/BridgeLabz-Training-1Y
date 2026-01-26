//Create a program to count the number of digits in an integer.
//Hint =>
//a. Get an integer input for the number variable.
//b. Create an integer variable count with value 0.
//c. Use a loop to iterate until number is not equal to 0.
//d. Remove the last digit from number in each iteration
//e. Increase count by 1 in each iteration.
//f. Finally display the count to show the number of digits
import java.util.Scanner;
class count{
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("enter a number:");
        int number=input.nextInt();
       int count=0;
       if(number==0){
        count=1;
       }
       else if (number<0) {
        System.out.println("enter positive number");
           }
           else{
       while (number!=0){
        number=number/10;
        count++;
       } 
       
        
           }System.out.println(count);
    }
    }