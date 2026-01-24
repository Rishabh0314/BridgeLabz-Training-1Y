import java.util.Scanner;
class CheckSmall{
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("enter first num");
        double a=input.nextDouble();
        System.out.println("enter second num");
        double b=input.nextDouble();
        System.out.println("enter third num");
        double c=input.nextDouble();
        if( a>b && a>c){
            System.out.println("first number is smallest");

        }
        else{
            System.out.println("first number is not smaller");
        }
    }
}