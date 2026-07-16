import javax.swing.*;

public class GUI1 {
    
    public GUI1() {
        JFrame j1 = new JFrame("My First Window");
        j1.setSize(400, 300); 
        j1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        j1.setVisible(true); 
    }
    
    public static void main(String[] args) {
        
        SwingUtilities.invokeLater(() -> new GUI1());
    }
}
