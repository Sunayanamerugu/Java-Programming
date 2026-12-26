import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public  class TrafficLight extends JFrame implements ActionListener{
    JRadioButton  red, yellow, green;
    JLabel message;
    ImageIcon r,y,g;
    TrafficLight(){
        red = new JRadioButton("RED");
        yellow = new JRadioButton("YELLOW");
        green = new JRadioButton("GREEN");
        
        message = new JLabel("Click a traffic light", JLabel.CENTER);
        red.addActionListener(this);
        yellow.addActionListener(this);
        green.addActionListener(this);

        ButtonGroup grp = new ButtonGroup();
        grp.add(red);
        grp.add(yellow);
        grp.add(green);

        setLayout(new BorderLayout());
        JPanel p = new JPanel();
        p.add(red); p.add(yellow); p.add(green);
        add(message, BorderLayout.NORTH);
        add(p, BorderLayout.CENTER);

        setTitle("Traffic Lights Simulation");
        setSize(300,300);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    public void actionPerformed(ActionEvent e){
        if(e.getSource() ==  red){
            message.setText("STOP");
        }
        else if(e.getSource()==yellow){
            message.setText("READY");
        }
        else {
            message.setText("GO");
        }
    }
public static void main (String args[]){
    new TrafficLight();
} 
}
