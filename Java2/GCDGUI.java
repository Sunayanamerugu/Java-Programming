import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
class GCDGUI extends JFrame implements ActionListener {
    JLabel l1,l2,l3;
    JTextField t1,t2,t3;
    JButton gcd,clear,exit;
    GCDGUI(){
        l1=new JLabel("Num1");
        l2=new JLabel("Num2");
        l3=new JLabel("GCD");

        t1=new JTextField(10);
        t2=new JTextField(10);
        t3=new JTextField(10);

        gcd=new JButton("GCD");
        clear=new JButton("Clear");
        exit=new JButton("Exit");

        gcd.addActionListener(this);
        clear.addActionListener(this);
        exit.addActionListener(this);

        setLayout(new FlowLayout());
        add(l1);add(t1);
        add(l2);add(t2);        
        add(l3);add(t3);
        add(gcd); add(clear); add(exit);
        setTitle("GCD");
        setSize(350,200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent e){
        if(e.getSource()==gcd){
            int a=Integer.parseInt(t1.getText());
            int b=Integer.parseInt(t2.getText());
            while(b!=0){
                int temp=b;
                b=a%b;
                a=temp;
            }
            t3.setText(String.valueOf(a));
        } else if(e.getSource()==clear){
            t1.setText("");
            t2.setText("");
            t3.setText("");
        } else if(e.getSource()==exit){
            System.exit(0);
        }
    }
    public static void main(String args[]){
        new GCDGUI();
    }
}