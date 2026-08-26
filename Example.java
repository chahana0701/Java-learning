public class Example{
    int num1=10;
    static int num2=20;
       void m1()
       {
        int num3=30;
        System.out.print("Result1 :"+ (num1+num2));//both instance and static variables can be used inside the method
        System.out.print("Result2 :"+ (num1+num2+num3));//num3 can be used only inside this methid and not outside m1

       }
       static void m2()
       {
        int num4=40;
        //System.out.print("Result3 :" +(num3+num4)); m3 is local variable so i can be used only inside m1
        System.out.print("Result3 :" +(num2+num4));
       // System.out.print("Result3 :" +(num1+num4)); num1 also cannot be used because instance variables cannot be used inside static method
       }
       public static void main(String[] args)
       {
       Example obj=new Example();
       obj.m1();
       Example.m2();
       }

}