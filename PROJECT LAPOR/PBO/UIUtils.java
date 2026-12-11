import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class UIUtils {

    public static class RoundedPanel extends JPanel {
        private final int radius;
        private final Color bgColor;
        private final Color borderColor;

        public RoundedPanel(int radius, Color bgColor, Color borderColor) {
            this.radius = radius;
            this.bgColor = bgColor;
            this.borderColor = borderColor;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth();
            int h = getHeight();
            if (bgColor != null) {
                g2.setColor(bgColor);
                g2.fillRoundRect(0, 0, w - 1, h - 1, radius, radius);
            }
            if (borderColor != null) {
                g2.setColor(borderColor);
                g2.drawRoundRect(0, 0, w - 1, h - 1, radius, radius);
            }
            g2.dispose();
            super.paintComponent(g);
        }
    }

    public static class PillBadge extends JLabel {
        private Color bg;
        private Color fg;

        public PillBadge(String text) {
            super(text, SwingConstants.CENTER);
            setFont(new Font("SansSerif", Font.BOLD, 11));
            setBorder(new EmptyBorder(4, 10, 4, 10));
            setOpaque(false);
            applySemanticColors(text);
        }

        public void setStatusText(String text) {
            setText(text);
            applySemanticColors(text);
            repaint();
        }

        private void applySemanticColors(String text) {
            String t = text == null ? "" : text.toLowerCase();
            if (t.contains("selesai") || t.contains("rendah")) {
                bg = LaporAdminApp.GREEN_BG;
                fg = LaporAdminApp.GREEN_FG;
            } else if (t.contains("proses") || t.contains("pengerjaan")) {
                bg = LaporAdminApp.BLUE_BG;
                fg = LaporAdminApp.BLUE_FG;
            } else if (t.contains("tinggi")) {
                bg = LaporAdminApp.RED_BG;
                fg = LaporAdminApp.RED_FG;
            } else {
                bg = LaporAdminApp.AMBER_BG;
                fg = LaporAdminApp.AMBER_FG;
            }
            setForeground(fg);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(bg);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 999, 999);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    public static JButton createPrimaryButton(String text) {
        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setBackground(LaporAdminApp.DARK_BTN);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 12));
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(false);
        btn.setBorder(new EmptyBorder(9, 16, 9, 16));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    public static JButton createOutlineButton(String text) {
        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 10, 10);
                g2.setColor(LaporAdminApp.BORDER_COLOR);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 10, 10);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setBackground(Color.WHITE);
        btn.setForeground(LaporAdminApp.TEXT_PRIMARY);
        btn.setFont(new Font("SansSerif", Font.BOLD, 12));
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(false);
        btn.setBorder(new EmptyBorder(8, 14, 8, 14));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    public static JPanel buildTimelineItem(String status, String timestamp, String actor, String note, boolean isFirst, boolean isLast) {
        JPanel row = new JPanel(new BorderLayout(12, 0));
        row.setOpaque(false);

        JPanel indicator = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                int cx = getWidth() / 2;
                int cy = 10;
                g2.setColor(LaporAdminApp.BORDER_COLOR);
                if (!isFirst) g2.drawLine(cx, 0, cx, cy);
                if (!isLast) g2.drawLine(cx, cy, cx, getHeight());

                g2.setColor(isFirst ? LaporAdminApp.BRAND_PINK : new Color(148, 163, 184));
                g2.fillOval(cx - 5, cy - 5, 10, 10);
                g2.dispose();
            }
        };
        indicator.setOpaque(false);
        indicator.setPreferredSize(new Dimension(20, 64));

        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.setOpaque(false);
        body.setBorder(new EmptyBorder(0, 0, 12, 0));

        JLabel titleLbl = new JLabel(status);
        titleLbl.setFont(new Font("SansSerif", Font.BOLD, 13));
        titleLbl.setForeground(LaporAdminApp.TEXT_PRIMARY);

        String sub = timestamp + (actor != null && !actor.isBlank() ? "  •  Oleh: " + actor : "");
        JLabel timeLbl = new JLabel(sub);
        timeLbl.setFont(new Font("SansSerif", Font.PLAIN, 11));
        timeLbl.setForeground(LaporAdminApp.TEXT_MUTED);

        body.add(titleLbl);
        body.add(Box.createRigidArea(new Dimension(0, 2)));
        body.add(timeLbl);

        if (note != null && !note.isBlank()) {
            JLabel noteLbl = new JLabel("<html><body style='width:340px;'>" + note + "</body></html>");
            noteLbl.setFont(new Font("SansSerif", Font.PLAIN, 12));
            noteLbl.setForeground(LaporAdminApp.TEXT_SECONDARY);
            body.add(Box.createRigidArea(new Dimension(0, 4)));
            body.add(noteLbl);
        }

        row.add(indicator, BorderLayout.WEST);
        row.add(body, BorderLayout.CENTER);
        return row;
    }
}