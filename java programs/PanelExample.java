import java.awt.*;
	public class PanelExample {
	public static void main(String[] args) {
	Frame f = new Frame("AWT Panel Example");
	f.setSize(400, 300);
	f.setLayout(null);
	Panel p= new Panel();
	p.setBounds(50, 50, 300, 150);
	p.setBackground(Color.lightGray);
	Label l = new Label("Enter Name:");
	TextField tf = new TextField(15);
	Button b = new Button("Submit");
	p.add(l);
	p.add(tf);
	p.add(b);
	f.add(p);
	f.setVisible(true);
        }
}