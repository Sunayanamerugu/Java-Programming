import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class MouseInnerClass extends JFrame{
    JLabel l;
    MouseInnerClass(){
        l = new JLabel("Click or Move Mouse");
        add(l);
        addMouseListener(new MyMouse());
        setLayout(new FlowLayout());
        setTitle("Mouse Events");
        setSize(400,200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    class MyMouse implements MouseListener{
        public void mouseClicked(MouseEvent e){
            l.setText("Mouse Clicked");
        }
        public void mousePressed(MouseEvent e){
            l.setText("Mouse Pressed");
        }
        public void mouseReleased(MouseEvent e){
            l.setText("Mouse Realsed");
        }
        public void mouseEntered(MouseEvent e){
            l.setText("Mouse Entered");
        }
        public void mouseExited(MouseEvent e){
            l.setText("Mouse Exited");
        }
    }
    public static void main (String [] args){
        new MouseInnerClass();
    }
}
