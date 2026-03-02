import javax.swing.JFrame;

public class ProjectFormApp {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Software Project Registration Form"); // [cite: 48]
        frame.setSize(500, 450); // [cite: 49]
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // [cite: 50]
        frame.add(new ProjectFormPanel()); // [cite: 51]
        frame.setVisible(true); // [cite: 52]
    }
}