import javax.swing.*;
import java.awt.*;
public class JWindowExample {
  public static void main(String[] args) {
	Window window = new JWindow()
	window.setSize(300, 150);
	window.setLayout(new BorderLayout());
	JLabel label = new JLabel("This is a JWindow (no title bar)",
SwingConstants. CENTER);
	window.add(fabel, BorderLayout.CENTER);
	window.setLocalionRelativeTo(null);
	window setVisible(true);
     try{
	Thread sleep(3000);
	catch (InterruptedException e){}
	window.dispose()
  	}
}