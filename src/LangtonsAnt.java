
import javax.swing.*;
import java.awt.*;

class LangtonsAnt extends JPanel {

    public static int CELL_W = 10;
    public static int CELL_H = 10;
    public static int NOR = 100;
    public static int NOC = 150;

    // NOTE(Tejas): True: WHITE   False: BLACK
    int antRow = 20;
    int antCol = 60;

    // TODO(Tejas): Make Use OF Enum
    public static boolean[][] state = new boolean[NOR][NOC];
    int antDir = 0; // 0: UP, 1: RIGHT, 2: DOWN, 3: LEFT

    public LangtonsAnt() {

        Timer timer = new Timer(100, e -> {
            update();
            repaint();
        });
        timer.start();
    }

    void update () {

        boolean currentState = state[antRow][antCol];
        state[antRow][antCol] = !currentState;

        if (currentState) { // for WHITE
            // move right
            if (antDir == 0) { //
                antCol++;
                antDir = 1;
            } else if (antDir == 1) {
                antRow++;
                antDir = 2;
            } else if (antDir == 2) {
                antCol--;
                antDir = 3;
            } else if (antDir == 3) {
                antRow--;
                antDir = 0;
            }
        } else { // for BLACK
            // move left
            if (antDir == 0) { //
                antCol--;
                antDir = 3;
            } else if (antDir == 1) {
                antRow--;
                antDir = 0;
            } else if (antDir == 2) {
                antCol++;
                antDir = 1;
            } else if (antDir == 3) {
                antRow++;
                antDir = 2;
            }
        }

        if (antRow < 0)    antRow = NOR - 1;
        if (antRow >= NOR) antRow = 0;
        if (antCol < 0)    antCol = NOC - 1;
        if (antCol >= NOC) antCol= 0;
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

                if (state[row][col]) {

                    g.setColor(Color.WHITE);

                    int x = col * CELL_W;
                    int y = row * CELL_H;

                    float blue = row / (float)NOR;
                    float green = col / (float)NOC;

                    Color c = new Color(0.2f, green, blue);
                    g.setColor(c);
                    g.fillRect(x, y, CELL_W, CELL_H);

                } else {
                    g.setColor(Color.BLACK);
                }

                g.fillRect(col * CELL_W, row * CELL_H, CELL_W, CELL_H);

                if (col == antCol && row == antRow) {
                    g.setColor(Color.RED);
                    g.fillRect(col * CELL_W, row * CELL_H, CELL_W, CELL_H);
                }
            }
        }
    }
}