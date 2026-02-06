import java.util.Scanner;
class angle 
{
    public static void main(String args[])
    {
        Scanner Scan=new Scanner(System.in);
        System.out.println("enter 3 angles");

        int a=Scan.nextInt();
        int b=Scan.nextInt();
        int c=Scan.nextInt();

        if (a+b+c==180)
        {
        System.out.println("triangle is formed");

        if (a==b || b==c || c==a)
        System.out.println("isosceles triangle");

        if(a==b && b==c)
        System.out.println("equilateral triangle");

        if(a==90 || b==90 || c==90)
        System.out.println("right angle triangle");
        }
        else
        System.out.println("triangle is not formed");
       
    }
} 