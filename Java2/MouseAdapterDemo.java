import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
class MouseAdapterDemo extends JFrame {
    JLabel l;
    MouseAdapterDemo() {
        l = new JLabel("Mouse Adapter Demo");
        add(l);
        addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                l.setText("Mouse Clicked");
            }
        });
        setLayout(new FlowLayout());
        setTitle("Mouse Adapter");
        setSize(300,200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    public static void main(String args[]) {
        new MouseAdapterDemo();
    }
}
