import java.util.Scanner;

class DayOfWeek{
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter date");
        int d=input.nextInt();
        System.out.println("enter month in number like january=1 and so on.. ");
        int m=input.nextInt();
        System.out.println("enter year");
        int y=input.nextInt();
        int y0 = y - (14 - m) / 12;
        int x = y0 + y0 / 4 - y0 / 100 + y0 / 400;
        int m0 = m + 12 * ((14 - m) / 12) - 2;
        int d0 = (d + x + (31 * m0) / 12) % 7;
         if (d0 == 1) {
            System.out.println("your day Of Week is Monday");
        }
        else if (d0 == 2) {
              System.out.println("your day Of Week is Tuesday");
            
        }
          else if (d0 == 3) {
              System.out.println("your day Of Week is Wednesday");
            
        }
          else if (d0 == 4) {
              System.out.println("your day Of Week is Thursday");
            
        }
          else if (d0 == 5) {
              System.out.println("your day Of Week is Friday");
            
        }  
        else if (d0 == 6) {
              System.out.println("your day Of Week is Saturday");
            
        }
          else if (d0 == 0) {
              System.out.println("your day Of Week is Sunday");
            
        }
    }
}