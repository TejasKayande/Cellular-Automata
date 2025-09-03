
import javax.swing.*;

public class Main {

    private static JFrame frame = new JFrame();
    // private static JPanel panel = new LangtonsAnt();
    // private static JPanel panel = new GameOfLife();
    private static JPanel panel = new FallingSand();

    public static void main(String args[]) {

        frame.setTitle("test");

        panel.setPreferredSize(panel.getPreferredSize());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setContentPane(panel);
        frame.pack();

        frame.setResizable(false);
        frame.setVisible(true);
    }
}
