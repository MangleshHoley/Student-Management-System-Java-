import java.util.Scanner;
class degree
{
    public static void main(String args[])
    {
        Scanner Scan=new Scanner(System.in);
        System.out.print("enter a temprature");
        int F=Scan.nextInt();
        double C;
        C=5/9.0*(F-32);
        System.out.print("degree celcius "+C);

    }
}