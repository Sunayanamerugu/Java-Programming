import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
class IntegerDivision extends JFrame implements ActionListener {
    JLabel l1, l2, l3;
    JTextField t1, t2, t3;
    JButton b1;
    IntegerDivision() {
        l1 = new JLabel("Num1");
        l2 = new JLabel("Num2");
        l3 = new JLabel("Result");

        t1 = new JTextField(10);
        t2 = new JTextField(10);
        t3 = new JTextField(10);
        t3.setEditable(false);

        b1 = new JButton("Divide");
        b1.addActionListener(this);

        setLayout(new FlowLayout());

        add(l1); add(t1);
        add(l2); add(t2);
        add(b1);
        add(l3); add(t3);
        setTitle("Integer Division");
        setSize(300,200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent e) {
        try {
            int num1 = Integer.parseInt(t1.getText());
            int num2 = Integer.parseInt(t2.getText());
            int result = num1/num2;
            t3.setText(String.valueOf(result));
        }
        catch(NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, ex);
        }
        catch(ArithmeticException ex) {
            JOptionPane.showMessageDialog(this, ex);
        }
    }
    public static void main(String args[]) {
        new IntegerDivision();
    }
}