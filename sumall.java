import java.util.Scanner;
class sumall 
{
    public static void main(String args[])
    {
        Scanner Scan=new Scanner(System.in);
        System.out.print("enter a any no=");
        int n=Scan.nextInt();
        int s=0;
        for(int i=1;i<=n;i++)
        {
            s=s+i;
        }
        System.out.print("sum of all no  is = "+s+" ");

    }
    
}
