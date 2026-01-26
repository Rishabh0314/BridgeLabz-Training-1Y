import java.util.Scanner;
class LeapYear{
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("enter the year after 1582");
        int year=input.nextInt();
        if (year>=1582) {
            if ((year%400 == 0) || (year%4 == 0 && year%100 != 0)) {
                System.out.println(+year+" is leap year");
            }
            else{
                System.out.println(+year+" is not a leap year");
            }

        }
        else{
            System.out.println("enter the year after 1582");
        }
    }
}