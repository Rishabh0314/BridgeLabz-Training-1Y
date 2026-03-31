package WrapperClass;

public class Q2 {
    public void WrapperToPrimitive() {
        Double num1=47.22;
        double num2=47.23;
        int num3=(int)num2;
        System.out.println("Double "+num1);
        System.out.println("double "+num2);
        System.out.println("int "+num3);


    }

    public static void main(String[] args) {
        Q2 q2=new Q2();
        q2.WrapperToPrimitive();
    }

}
