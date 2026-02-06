import java.util.Scanner;
class triangle
{
    public static void main(String args[])
    {
        Scanner Scan=new Scanner(System.in);
        System.out.println("enter any three angles");
        int a=Scan.nextInt();
        int b=Scan.nextInt();
        int c=Scan.nextInt();

        if (a+b+c==180)
        System.out.println("Tringle is formed");

        else
        System.out.println("Triangle is not formed");
        }

}
    

