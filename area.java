
import java.util.Scanner;
class area

{
public static void main(String[] args)
{
Scanner Scan=new Scanner(System.in);
System.out.print("enter a radius of circle");
int r=Scan.nextInt();
double A,C;
A=3.14*r*r;
C=2*3.14*r;

System.out.println("area is"+A);
System.out.println("circumference is"+C);
}
}