import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
class KeyboardInnerClass extends JFrame {
    JTextField t;
    KeyboardInnerClass() {
        t = new JTextField(20);
        add(t);
        t.addKeyListener(new MyKey());
        setLayout(new FlowLayout());
        setTitle("Keyboard Events");
        setSize(300,200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    class MyKey implements KeyListener {
        public void keyPressed(KeyEvent e) {
            t.setText("Key Pressed : " + e.getKeyChar());
        }
        public void keyReleased(KeyEvent e) {
            t.setText("Key Released : " + e.getKeyChar());
        }
        public void keyTyped(KeyEvent e) {
            t.setText("Key Typed : " + e.getKeyChar());
        }
    }
    public static void main(String args[]) {
        new KeyboardInnerClass();
    }
}