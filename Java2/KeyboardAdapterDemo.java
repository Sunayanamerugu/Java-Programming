import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
class KeyboardAdapterDemo extends JFrame {
    JTextField t;
    KeyboardAdapterDemo() {
        t = new JTextField(20);
        add(t);
        t.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                t.setText("Key Typed : " );
            }
        });
        setLayout(new FlowLayout());
        setTitle("Keyboard Adapter");
        setSize(300,200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    public static void main(String args[]) {
        new KeyboardAdapterDemo();
    }
}