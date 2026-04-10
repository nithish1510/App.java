import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class SimpleCalculater extends JFrame
{
    JTextField textbox1 = new JTextField(25);
    JLabel lbl = new JLabel("");

    SimpleCalculater()
    {
        setTitle("vanakam");
        setSize(300,300);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        add(textbox1);
        add(lbl);
        JButton button1 = new JButton("vanakam ! click me");
        add(button1);
        JButton button2 = new JButton("Clear");
        add(button2);
        button1.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e)
            {
                String text = textbox1.getText();
                lbl.setText("vanakam " + text);
                lbl.setFont(new Font("Arial", Font.BOLD, 26));
            }
        });

        button2.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e)
            {
                textbox1.setText("");
                lbl.setText("");
            }
        });

        setVisible(true);
    }

    public static void main(String args[])
    {
        new SimpleCalculater();
    }
}