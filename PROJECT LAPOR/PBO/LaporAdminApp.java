import javax.swing.*;
import java.awt.*;

public class LaporAdminApp {
    public static final Color BG_APP = new Color(248, 249, 252);
    public static final Color BG_WHITE = Color.WHITE;
    public static final Color BG_SUBTLE = new Color(241, 245, 249);
    public static final Color BRAND_PINK = new Color(225, 29, 116);
    public static final Color BRAND_PINK_SOFT = new Color(253, 242, 248);
    public static final Color DARK_BTN = new Color(15, 23, 42);
    public static final Color TEXT_PRIMARY = new Color(15, 23, 42);
    public static final Color TEXT_SECONDARY = new Color(71, 85, 105);
    public static final Color TEXT_MUTED = new Color(100, 116, 139);
    public static final Color BORDER_COLOR = new Color(226, 232, 240);

    public static final Color GREEN_BG = new Color(220, 252, 231);
    public static final Color GREEN_FG = new Color(22, 101, 52);
    public static final Color BLUE_BG = new Color(219, 234, 254);
    public static final Color BLUE_FG = new Color(30, 64, 175);
    public static final Color AMBER_BG = new Color(254, 243, 199);
    public static final Color AMBER_FG = new Color(146, 64, 14);
    public static final Color RED_BG = new Color(254, 226, 226);
    public static final Color RED_FG = new Color(153, 27, 27);

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
            }
            ReportModel model = new ReportModel();
            MainFrame frame = new MainFrame(model);
            frame.setVisible(true);
        });
    }
}