import java.util.Scanner;
class RelationalOperator{
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("enter your age");
        int age=input.nextInt();
    System.out.println(age);
    if (age >= 18)
    System.err.println("you are allowed");
    else
    System.err.println("you are not allowed");
    }
}