import javax.swing.*;

public class GUI2 extends JFrame {

    GUI2(String s1) {
        super(s1);
    }

    GUI2() {

    }

    void setCompo()
    {
        JLabel l1=new JLabel("Welcome");
        setLayout(null);
        l1.setBounds(200,200,100,30);
        add(l1);
        JButton b1=new JButton("Save");
        setLayout(null);
        b1.setBounds(210,210,100,30);
        add(b1);
    }
    public static void main(String[] args) {
        GUI2 g1 = new GUI2("My Page");
        g1.setVisible(true);
        g1.setSize(700, 400);

        g1.setCompo();



    }

}
