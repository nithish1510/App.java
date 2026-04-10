import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class SimpleTextFormatter extends JFrame
{
  JTextField textField=new textField(15);
  JTextArea textArea=new JTextArea (5, 20);
public SimpleTextFormatter) (
setTitle("Text Formatter");
setSize(300, 250);
setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
setLayout(new FlowLayout));
textField = new JTextField(15);
add(textFied);
JButton formatButton = new JButton("Format Text");
add(formatButton);
textArea = new JTextArea(5, 20);
textArea.setEditable(false);
add|new JScrol|Pane(textArea));
formatButton.addActionListener(new ActionListener()) {
public void actionPerformed(ActionEvent e)
{
formatText();
});
setVisible(true);
private void formatText)
{
String text = textField.getText();
textArea.setText(text);
textArea.setFont(new Font("Arial", Font.BOLD, 16));
public static void main(String[] args);
new SimpleTextFormatter);
}
}