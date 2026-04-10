import java.awt*;
class AWTExample2{
      AWTExample2(){
Frame f = new Frame();
Label l = new Label("Employee id ");
Button b = new Button ("Submit");
TextField t = new TextField();
      l.SetBounds(20,80,80,30);
      t.SetBounds(20,150,80,30);
      b.SetBounds(100,100,80,30);
      f.add(b);
      f.add(l);
      f.add(t);
      f.SetSize(400,300);
      f.SetTitle("Emplyee info");
      f.SetLayout(null);
      f.SetVisible(true);
      }
      public static void main (String args []) 
      {
         AWTExample2awt - obj = new
         AWTExample2();
         }
}