interface Area 
{
  final static float pi=3.14F;
  float compute(float x , float y);
}
class Rectangle implements Area 
{
  public float compute (float x , float y)
  {
    return (x*y);
  }
}
class Circle implements Area 
{
  public float compute (float x, float y)
  {
    return (pi*x*x);
  }
}
class interfaceTest
{
  public static void main (String args [])
  {
    Rectangle rect = newRectangle();
    Circle ci = newCircle();
    Area area ;
    area = rect ;
    System.out.println("area of the rectangle = "+ area.compute(10,20));
    }
} 