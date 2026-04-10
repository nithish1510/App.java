import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
class GreetingApp extends JFrame implements ActionListener{
    JLabel label ;
    JTextField tf ;
    JButton btn;
    GreetingApp(){
       setTitle("Event Handling Demo");
       setLayout(new FlowLayout());
       label = new JLabel("Enter Name:");
 	tf = new JTextField(15);
       btn = new JButton("Greet");
      add(label);
      add(tf);
      add(btn);
      btn.addActionListener(this);
      setSize(300,180);
      setDefaultCloseOPeration(JFrame.EXIT_ON_CLOSE);
      setVisible(true);
 }
public void actionPerformed(ActionEvent e){
    String name = tf.getText();
    label.setText("Hello,"+name + "!");
}
public static void main (String[] args){
   new GreetingApp();
}
}