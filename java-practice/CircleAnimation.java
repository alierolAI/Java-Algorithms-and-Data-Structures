import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class isparcigi extends JPanel implements Runnable{
    Color renk;
    int a;
    public isparcigi(int _a){
        (new Thread(isparcigi.this)).start();
        renk=Color.red;
        a=_a;
    }
    @Override
    public void paintComponent(Graphics g) {
        setBackground(Color.white);
        super.paintComponent(g);
        g.fillRect(175,45,110,310);
        if(renk==Color.red){
            g.setColor(Color.red);
        }else {
            g.setColor(Color.white);
        }
        g.fillOval(180,50,100,100);
        if(renk==Color.yellow){
            g.setColor(Color.yellow);
        }
        else{
            g.setColor(Color.white);
        }
        g.fillOval(180,150,100,100);
        if(renk==Color.green){
            g.setColor(Color.green);
        }
        else{
            g.setColor(Color.white);
        }
        g.fillOval(180,250,100,100);
    }
    @Override
    public void run() {
        try {
            for (int i=0;i<a;i++){
                Thread.sleep(500);
                renk = Color.yellow;
                repaint();
                Thread.sleep(500);
                renk = Color.green;
                repaint();
                Thread.sleep(500);
                renk = Color.red;
                repaint();
            }
        }catch(InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
public class CircleAnimation {
    public static void main(String[] args) {
        JFrame form = new JFrame();
        form.setTitle("uyarı");
        form.setSize(400, 400);
        form.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        form.setVisible(true);
        form.setLocationRelativeTo(null);
        isparcigi is1 = new isparcigi(10);
        form.add(is1);

    }
}