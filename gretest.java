import java.util.Scanner;
public class gretest 
{
    public static void main(String args[])
    {
        Scanner Scan=new Scanner(System.in);
        System.out.println("enter a any 4 numbers=");
        
        int a=Scan.nextInt();
        int b=Scan.nextInt();
        int c=Scan.nextInt();
        int d=Scan.nextInt();

        int x,y,z;
        x=a>b? a:b;
        y=c>d? c:d;
        z=x>y? x:y;
        
        System.out.println("gretest number is="+z);
         }
    
}
