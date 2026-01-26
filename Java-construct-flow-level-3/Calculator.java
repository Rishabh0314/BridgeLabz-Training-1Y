import java.util.Scanner;
class Calculator{
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter first number:");
        double a=input.nextDouble();
        System.out.println("Enter second number:");
        double b=input.nextDouble();
        input.nextLine();
        System.out.println("Enter operator (add,sub,multiply,divide)");
        String op=input.nextLine().toLowerCase();
        double result;
        switch(op){
            case "add":
                result=a+b;
                System.out.println(result);
                break;
            case "sub":
                result=a-b;
                System.out.println(result);
                break;
            case "multiply":
                result=a*b;
                System.out.println(result);  
                break; 
            case "divide":
                if(b!=0){
                result=a/b;
                System.out.println(result);
                break;}
                else{
                    System.out.println("invalid ,can not divide by zero:");
                    break;
                }
            
            default:
                System.out.println("invalid operator");
                break;
        }
        {

        }
    }
}