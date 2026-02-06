import java.util.Scanner;
 class sum 
{
    public static void main(String args[])
    {
        Scanner Scan=new Scanner(System.in);
        System.out.println("enter any no");
        int n=Scan.nextInt();

        if(n>=10 && n<=99)
        {
            int f,l,s;
            f=n/10;
            l=n%10;
            s=f+l;
            System.out.println("sum of two digit no is  "+s);
        }
        else
             System.out.println("enter no is not two digit no");
        
    }
    
}
