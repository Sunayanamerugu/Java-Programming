import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PrimeNumbers extends JFrame implements ActionListener{
    JLabel l1, l2;
    JTextField t1;
    JTextArea ta;
    JButton b;

    PrimeNumbers(){
    l1 = new JLabel("Enter a number");
    l2 = new JLabel("Prime numbers");
    t1 = new JTextField(15);
    ta = new JTextArea(10, 10);
    ta.setEditable(false);
    b = new JButton("Display");
    b.addActionListener(this);

    setLayout(new FlowLayout());
    add(l1); add(t1);
    add(b); 
    add(l2); 
    add(new JScrollPane(ta));
    
    setTitle("Prime Numbers");
    setSize(300,300);
    setVisible(true);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    public void actionPerformed (ActionEvent e){
        ta.setText("");
        int n = Integer.parseInt(t1.getText());
        for(int i=2;i<=n;i++){
            boolean prime = true;
            for(int j=2;j<=i/2;j++){
                if (i%j==0){
                    prime = false;
                    break;
                }
            } if(prime){
                ta.append(i+"\n");
            }
        }
    }
    public static void main (String[] args){
        new PrimeNumbers();
    }
}
