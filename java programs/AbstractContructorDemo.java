abstract class Vehicle {
  Vehicle()
{
   System.out.println("Vehicle constructor");
}
  abstract void start ();
  }
class Bike extrends Vehicle{
  void start (){
     System.out.println("Bike start with kick");
   }
  }
public class AbstractContructorDemo{
  public static void main (String args []){
    Vehicle v = new Bike();
   }
}