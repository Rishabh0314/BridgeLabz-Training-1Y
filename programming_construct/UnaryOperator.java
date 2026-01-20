import java.util.Scanner;
class UnaryOperator{
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("enter a num");
        float value=input.nextFloat();
        System.err.println(value--);
        System.err.println(--value);
    
    }
}