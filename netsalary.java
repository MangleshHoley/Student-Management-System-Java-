 import java.util.Scanner;
 class netsalary
{
    public static void main(String args[])
    {
        Scanner Scan=new Scanner(System.in);
        System.out.println("enter a basic salary=");
        int basic=Scan.nextInt();

        int HRA=basic>=10000? 5000:3000;
        int TA=basic>=15000? 2000:1000;
        int itax=basic>=20000? 2500:0;
         
        int netsal=basic+HRA+TA-itax;

        System.out.println("net salary is="+netsal);
    
    }
    
}
