import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class LoginS extends JFrame {
    JLabel l1, l2, l3, l4;
    JTextField t1, t2;
    JButton b1, b2,b3;

    LoginS(String s1) {
        super(s1);
    }

    LoginS() {
    }

    void setComponents() {

        Cursor c1=new Cursor(Cursor.WAIT_CURSOR);
        Font f1=new Font("Times New Roman",Font.ITALIC,28);
        l1 = new JLabel("Welcome to My Page");
        l1.setFont(f1);
        l1.setForeground(Color.blue);
        l2 = new JLabel("UserName");
        l3 = new JLabel("Password");
        l4 = new JLabel();
        t1 = new JTextField();
        t2 = new JTextField();
        b1 = new JButton("Login");
        b2 = new JButton("Clear");
        b1.setCursor(c1);
        b3=new JButton("add");
        setLayout(null);
        
        add(l1);
        add(l2);
        add(l3);
        add(l4);
        add(t1);
        add(t2);
        add(b1);
        add(b2);
        add(b3);
        
        l1.setBounds(100, 50, 300, 25);

        
        l2.setBounds(100, 200, 100, 25);
        t1.setBounds(250, 200, 150, 25);

        
        l3.setBounds(100, 250, 100, 25);
        t2.setBounds(250, 250, 150, 25);

        
        b1.setBounds(150, 350, 100, 25);
        b2.setBounds(300, 350, 100, 25);
        
        
        l4.setBounds(100, 400, 300, 25);

        b3.setBounds(350,400,100,25);

        // Action Listeners for button first create the action listener after the main
        b1.addActionListener(new ActionListener() 
        {
             public void actionPerformed(ActionEvent e1) {
            String s1 = t1.getText();
            String s2 = t2.getText();
            if (s1.equals("pranav") && s2.equals("pooja")) {
                l4.setText("Login Success");
            } else {
                l4.setText("Login Failed");
            }
        }
            
        });
    
        
        
        b2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                t1.setText("");
                t2.setText("");
                l4.setText("");
            }
        });

        b3.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e2)
            {

                try {
                    int a=Integer.parseInt(t1.getText());
                    int b=Integer.parseInt(t2.getText());

                    int c=a+b;
                    l4.setText("Addition is"+c);

                } catch (Exception e) {
                    // TODO: handle exception
                }
            }

        });
    }

    public static void main(String[] args) {
        LoginS s1 = new LoginS("Login Page");
        s1.setSize(500, 500);
        s1.setComponents(); 
        s1.setVisible(true);
        s1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

}
