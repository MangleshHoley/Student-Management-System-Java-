import java.util.Scanner; 
class grade 
{
public static void main(String args[]) 
{
    Scanner Scan=new Scanner(System.in);
    System.out.println("enter a salary");

    int sal=Scan.nextInt();
     
    if (sal>50000)

    System.out.println("grade A");

    else
        if (sal>25000)

          System.out.println("grade B");

        else 
            if (sal>15000)

            System.out.println("grade C");

            else 
            System.out.println("grade D");
}
         
}
