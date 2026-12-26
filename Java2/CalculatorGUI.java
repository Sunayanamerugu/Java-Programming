import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class CalculatorGUI extends JFrame implements ActionListener{
    JTextField t;
    JButton b0,b1,b2,b3,b4,b5,b6,b7,b8,b9;
    JButton add,sub,mul,mod,eq,clr;

    int num1=0,num2=0;
    char op;
    CalculatorGUI(){
        t = new JTextField();

        b0 = new JButton("0");
        b1 = new JButton("1");
        b2 = new JButton("2");
        b3 = new JButton("3");
        b4 = new JButton("4");
        b5 = new JButton("5");
        b6 = new JButton("6");
        b7 = new JButton("7");
        b8 = new JButton("8");
        b9 = new JButton("9");

        add = new JButton("+");
        sub = new JButton("-");
        mul = new JButton("*");
        mod = new JButton("%");
        eq = new JButton("=");
        clr = new JButton("C");

        b0.addActionListener(this);
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        b5.addActionListener(this);
        b6.addActionListener(this);
        b7.addActionListener(this);
        b8.addActionListener(this);
        b9.addActionListener(this);

        add.addActionListener(this); 
        sub.addActionListener(this);
        mul.addActionListener(this); 
        mod.addActionListener(this);
        eq.addActionListener(this);  
        clr.addActionListener(this);

        setLayout(new BorderLayout());
        add(t, BorderLayout.NORTH);
        JPanel p = new JPanel();
        p.setLayout(new GridLayout(4,4,5,5));

        p.add(b7); p.add(b8); p.add(b9); p.add(add);
        p.add(b4); p.add(b5); p.add(b6); p.add(sub);
        p.add(b1); p.add(b2); p.add(b3); p.add(mul);
        p.add(clr); p.add(b0); p.add(eq); p.add(mod);
        
        add(p, BorderLayout.CENTER);

        setTitle("Simple Calculator");
        setSize(300,300);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    public void actionPerformed(ActionEvent e){
        if(e.getSource()==b0) t.setText(t.getText()+"0");
        if(e.getSource()==b1) t.setText(t.getText()+"1");
        if(e.getSource()==b2) t.setText(t.getText()+"2");
        if(e.getSource()==b3) t.setText(t.getText()+"3");
        if(e.getSource()==b4) t.setText(t.getText()+"4"); 
        if(e.getSource()==b5) t.setText(t.getText()+"5");
        if(e.getSource()==b6) t.setText(t.getText()+"6");
        if(e.getSource()==b7) t.setText(t.getText()+"7");
        if(e.getSource()==b8) t.setText(t.getText()+"8"); 
        if(e.getSource()==b9) t.setText(t.getText()+"9");

        if(e.getSource()==add){
            if(t.getText().trim().isEmpty()){
                JOptionPane.showMessageDialog(this,"Please enter the first number."); 
                return;
            }
            num1 = Integer.parseInt(t.getText());
            op = '+';
            t.setText("");
        }
        if(e.getSource()==sub){
            num1 = Integer.parseInt(t.getText());
            op = '-';
            t.setText("");
        }
        if(e.getSource()==mul){
            num1 = Integer.parseInt(t.getText());
            op = '*';
            t.setText("");
        }
        if(e.getSource()==mod){
            num1 = Integer.parseInt(t.getText());
            op = '%';
            t.setText("");
        }
        if(e.getSource()==eq){
            if(t.getText().trim().isEmpty()){
                JOptionPane.showMessageDialog(this,"Please enter the second number.");
                return;
            }
            num2 = Integer.parseInt(t.getText());
            int result = 0;
            switch(op){
                case '+':
                    result = num1 + num2;
                    break;
                case '-':
                    result = num1 - num2;
                    break;
                case '*':
                    result = num1 * num2;
                    break;
                case '%':
                    result = num1 % num2;
                    break;
            }
            t.setText(String.valueOf(result));
        }
        if(e.getSource()==clr){
            t.setText("");
        }
    }
    public static void main(String[] args){
        new CalculatorGUI();
    }
}