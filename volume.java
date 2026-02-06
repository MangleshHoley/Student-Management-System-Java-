import java.util.Scanner;
class volume 
{
    public static void main(String args[])
    {
        Scanner Scan=new Scanner(System.in);
        System.out.print("enter a radius");
        int r=Scan.nextInt();
        double v;
        v=4/3.0*3.14*r*r*r;
        
        System.out.print("volume is    "+v);

    }
}