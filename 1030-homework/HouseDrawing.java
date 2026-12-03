import javax.swing.*;
import java.awt.*;

public class HouseDrawing extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // 1. 天空與草地
        g.setColor(new Color(135, 206, 235));
        g.fillRect(0, 0, 500, 320);
        g.setColor(new Color(76, 175, 80));
        g.fillRect(0, 320, 500, 80);

        // 2. 太陽（圓心 420,70，半徑 35）
        g.setColor(Color.YELLOW);
        g.fillOval(385, 35, 70, 70);
        g.setColor(Color.ORANGE);
        for (int i = 0; i < 8; i++) {
            double angle = Math.toRadians(i * 45);
            int x1 = (int) (420 + 45 * Math.cos(angle));
            int y1 = (int) (70 + 45 * Math.sin(angle));
            int x2 = (int) (420 + 65 * Math.cos(angle));
            int y2 = (int) (70 + 65 * Math.sin(angle));
            g.drawLine(x1, y1, x2, y2);
        }

        // 3. 雲朵（3 個重疊的橢圓）
        g.setColor(Color.WHITE);
        g.fillOval(60, 55, 70, 45);
        g.fillOval(95, 35, 70, 55);
        g.fillOval(130, 55, 70, 45);

        // 4. 房屋主體
        g.setColor(new Color(255, 228, 181));
        g.fillRect(160, 200, 200, 140);
        g.setColor(Color.BLACK);
        g.drawRect(160, 200, 200, 140);

        // 5. 屋頂（三條線）
        g.setColor(Color.RED);
        g.drawLine(140, 200, 260, 115);
        g.drawLine(260, 115, 380, 200);
        g.drawLine(380, 200, 140, 200);

        // 6. 門與門把
        g.setColor(new Color(139, 69, 19));
        g.fillRoundRect(235, 270, 50, 70, 15, 15);
        g.setColor(Color.YELLOW);
        g.fillOval(273, 302, 7, 7);

        // 7. 窗戶（左、右）
        drawWindow(g, 180, 220);
        drawWindow(g, 295, 220);

        // 8. 簽名
        g.setColor(Color.BLACK);
        g.setFont(new Font("Dialog", Font.BOLD, 16));
        g.drawString("A1143315 孫驊辰", 10, 390);
    }

    // 畫一扇窗戶：寬 45、高 40
    private void drawWindow(Graphics g, int x, int y) {
        g.setColor(Color.WHITE);
        g.fillRect(x, y, 45, 40);
        g.setColor(Color.BLACK);
        g.drawRect(x, y, 45, 40);
        g.drawLine(x + 22, y, x + 22, y + 40);   // 直線
        g.drawLine(x, y + 20, x + 45, y + 20);   // 橫線
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("小房子");
        HouseDrawing panel = new HouseDrawing();
        panel.setPreferredSize(new Dimension(500, 400));
        frame.add(panel);
        frame.pack();
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}