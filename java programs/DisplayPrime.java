import java.util.Scanner;
class DisplayPrime{
    public static void main (String arg [])
    {
        Scanner a =new Scanner (System.in);
        System.out.println("Enter a limit in integer:");
        int n = a.nextInt();
        System.out.println("prime num up to "+n+":");
        for(int i=2;i<=n;i++)
        {
            boolean isprime =true;
            for(int j=2;j*j<=i;j++)
            {
                if (i%j==0){

                    isprime=false;
                    break;
                }
            }
            if(isprime){

            System.out.print(i+" ");
            }
        }
    }
}