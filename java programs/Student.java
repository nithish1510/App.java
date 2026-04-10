import java.util.Scanner; 
class Student {
    public static void main(String[] arg ){
    Scanner a = new Scanner (System.in);
    System.out.println("enter the roll .:");
    int roll = a.nextInt();

   System.out.println("enter the name.:");
    String name  =a.next();
    System.out.println("roll.:"+roll);
    System.out.println("name.:"+name);
    }
}