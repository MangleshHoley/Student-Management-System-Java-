import java.util.Scanner;
public class numbers 
{
    public static void main(String args[])
    {
        Scanner Scan=new Scanner(System.in);
        int n,s=0;
        do{
            System.out.print("enter a number=");
            n=Scan.nextInt();
            s=s+n;
        }while (n!=0);

        System.out.print("sum of all numbers="+s);
        
    }
}
    

