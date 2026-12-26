import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class FactorialGUI extends JFrame implements ActionListener {
    JLabel l1, l2; JTextField t1, t2; JButton b1;
    FactorialGUI(){
        l1 = new JLabel("Enter a number: "); 
        l2 = new JLabel("Factorial Value is: ");

        t1 = new JTextField(10); 
        t2 = new JTextField(10);
        t2.setEditable(false);

        b1 = new JButton("Calculate");
        b1.addActionListener(this); //Registering Action Listener
        
        setLayout(new GridLayout(3,2,10,10));
        add(l1); add(t1); 
        add(new JLabel (" ")); add(b1);
        add(l2); add(t2); 
        setTitle("Factorial Calculator");
        setSize(500,400);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    public void actionPerformed(ActionEvent ae){
        int num = Integer.parseInt(t1.getText());
        long fact = 1;
        for(int i=1; i<=num; i++){
            fact = fact * i;
        }
        t2.setText(String.valueOf(fact));
    }
    public static void main(String[]args){
        new FactorialGUI();
    }
}
