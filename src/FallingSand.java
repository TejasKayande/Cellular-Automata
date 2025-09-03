
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class FallingSand extends JPanel {

    public static int CELL_W = 10;
    public static int CELL_H = 10;
    public static int NOR = 100;
    public static int NOC = 150;

    private boolean state[][] = new boolean[NOR][NOC];

    private boolean mouseDown = false;
    private int mouseX = 0;
    private int mouseY = 0;

    public FallingSand() {

        for (int row = 10; row < 15; row++) {
            for (int col = 10; col < 15; col++) {
                state[row][col] = true;
            }
        }

        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                mouseDown = true;
                mouseX = e.getX();
                mouseY = e.getY();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                mouseDown = false;
            }
        });

        addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                if (mouseDown) {
                  mouseX = e.getX();
                  mouseY = e.getY();
                }
            }
        });

        Timer timer = new Timer(10, e -> {
            update();
            repaint();
        });
        timer.start();
    }

    void update() {

        if (mouseDown) {
            int col = mouseX / CELL_W;
            int row = mouseY / CELL_H;

            if (col >= 0 && col < NOC && row >= 0 && row < NOR) {
                state[row][col] = true;
            }
        }

        boolean newState[][] = new boolean[NOR][NOC];

        for (int row = NOR - 1; row >= 0; row--) {
            for (int col = 0; col < NOC; col++) {

                if (state[row][col]) {
                    int newRow = row + 1;

                    if (newRow < NOR) {
                        if (!state[newRow][col] && !newState[newRow][col]) {
                          newState[newRow][col] = true;
                          continue;
                        }

                        // check left
                        if (col > 0 && !state[newRow][col - 1] && !newState[newRow][col - 1]) {
                            newState[newRow][col - 1] = true;
                            continue;
                        }

                        // check right
                        else if (col < NOC - 1 && !state[newRow][col + 1] && !newState[newRow][col + 1]) {
                            newState[newRow][col + 1] = true;
                            continue;
                        }
                    }

                    newState[row][col] = true;
                }
            }
        }

        state = newState;
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(CELL_W * NOC, CELL_H * NOR);
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.BLACK);
        g.fillRect(0, 0, NOC * CELL_W, NOR * CELL_H);

        for (int row = 0; row < NOR; row++) {
            for (int col = 0; col < NOC; col++) {

                if (state[row][col] == true) {
                    float red   = (float)(225.0f / 255.0f);
                    float green = (float)(208.0f / 255.0f);
                    float blue  = (float)(114.0f / 255.0f);
                    g.setColor(new Color(red, green, blue));
                } else  {
                    g.setColor(Color.BLACK);
                } 

                g.fillRect(col * CELL_W, row * CELL_H, CELL_W, CELL_H);
            }
        }
    }
}
