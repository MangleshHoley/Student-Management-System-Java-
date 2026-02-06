import java.util.Scanner;
class evenodd
{
    public static void main(String args[])
    {
        Scanner Scan=new Scanner(System.in);
        int s1=0;
        int s2=0;

        for(int i=1;i<=10;i++)
        {
            System.out.print("enter a any no=");
            int n=Scan.nextInt();
            if(n%2==0)
            s1=s1+n;
            else
            s2=s2+n;
        }
            System.out.println("sum of all even no="+s1);
            System.out.println("sum of all odd no="+s2);
    }
}