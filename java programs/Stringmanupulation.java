import java.util.Scanner;
class Stringmanupulation {
    public static void main (String [] args)
{
   Scanner scanner = new Scanner(System.in);
   System.out.println("enter the firstString");
   String firstString =scanner.nextLine();
   char[] firstCharArray = firstString.toCharArray();
   int length = firstCharArray.length;
   System.out.println("Length of the firstString:"+length);
   System.out.print("Enter a position to find the character (0 to"+(length-1)+"):");
   int position = scanner.nextInt();
   if (position>=0 && position<length)
   {
      char characterAtPosition= firstCharArray[position];
      System.out.println("Character at position "+ position +":"+ characterAtPosition);
      }
   else
  {
      System.out.println("Invalid position!");
      }
  }
}