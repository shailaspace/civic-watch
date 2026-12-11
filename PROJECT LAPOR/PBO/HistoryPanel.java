import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class HistoryPanel extends JPanel {
    private final ReportModel model;
    private final MainFrame mainFrame;

    private final JLabel reportHeadingLbl = new JLabel();
    private final JPanel timelineContainer = new JPanel();
    private final JLabel summaryInfoLbl = new JLabel();

    public HistoryPanel(ReportModel model, MainFrame mainFrame) {
        this.model = model;
        this.mainFrame = mainFrame;

        setLayout(new BorderLayout(0, 18));
        setBackground(LaporAdminApp.BG_APP);
        setBorder(new EmptyBorder(24, 28, 28, 28));

        JPanel head = new JPanel();
        head.setLayout(new BoxLayout(head, BoxLayout.Y_AXIS));
        head.setOpaque(false);

        JLabel title = new JLabel("Riwayat Laporan");
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        JLabel sub = new JLabel("Lihat riwayat perubahan status laporan");
        sub.setForeground(LaporAdminApp.TEXT_MUTED);

        head.add(title);
        head.add(Box.createRigidArea(new Dimension(0, 3)));
        head.add(sub);
        add(head, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridBagLayout());
        grid.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.gridy = 0;
        gbc.weighty = 1.0;

        // Kiri: Riwayat Perubahan Status
        gbc.gridx = 0;
        gbc.weightx = 0.62;
        gbc.insets = new Insets(0, 0, 0, 16);

        UIUtils.RoundedPanel leftCard = new UIUtils.RoundedPanel(14, LaporAdminApp.BG_WHITE, LaporAdminApp.BORDER_COLOR);
        leftCard.setLayout(new BorderLayout(0, 14));
        leftCard.setBorder(new EmptyBorder(20, 22, 20, 22));

        JPanel leftHeader = new JPanel();
        leftHeader.setLayout(new BoxLayout(leftHeader, BoxLayout.Y_AXIS));
        leftHeader.setOpaque(false);

        JLabel secTitle = new JLabel("Riwayat Perubahan Status");
        secTitle.setFont(new Font("SansSerif", Font.BOLD, 16));
        reportHeadingLbl.setFont(new Font("SansSerif", Font.PLAIN, 13));
        reportHeadingLbl.setForeground(LaporAdminApp.TEXT_MUTED);

        leftHeader.add(secTitle);
        leftHeader.add(Box.createRigidArea(new Dimension(0, 4)));
        leftHeader.add(reportHeadingLbl);

        timelineContainer.setLayout(new BoxLayout(timelineContainer, BoxLayout.Y_AXIS));
        timelineContainer.setOpaque(false);

        leftCard.add(leftHeader, BorderLayout.NORTH);
        leftCard.add(timelineContainer, BorderLayout.CENTER);
        grid.add(leftCard, gbc);

        // Kanan: Ringkasan Laporan
        gbc.gridx = 1;
        gbc.weightx = 0.38;
        gbc.insets = new Insets(0, 0, 0, 0);

        UIUtils.RoundedPanel rightCard = new UIUtils.RoundedPanel(14, LaporAdminApp.BG_WHITE, LaporAdminApp.BORDER_COLOR);
        rightCard.setLayout(new BorderLayout(0, 14));
        rightCard.setBorder(new EmptyBorder(20, 22, 20, 22));

        JLabel sumTitle = new JLabel("Ringkasan Laporan");
        sumTitle.setFont(new Font("SansSerif", Font.BOLD, 16));

        summaryInfoLbl.setVerticalAlignment(SwingConstants.TOP);

        JButton detailBtn = UIUtils.createOutlineButton("Lihat Detail Laporan");
        detailBtn.addActionListener(e -> mainFrame.openDetail(mainFrame.getSelectedReportId()));

        rightCard.add(sumTitle, BorderLayout.NORTH);
        rightCard.add(summaryInfoLbl, BorderLayout.CENTER);
        rightCard.add(detailBtn, BorderLayout.SOUTH);

        grid.add(rightCard, gbc);
        add(grid, BorderLayout.CENTER);
        refreshData();
    }

    public void refreshData() {
        ReportModel.DamageReport r = model.findById(mainFrame.getSelectedReportId());
        if (r == null) return;

        reportHeadingLbl.setText(r.title + "  " + r.id);
        summaryInfoLbl.setText("<html><div style='font-family:SansSerif;line-height:1.6;'>"
                + "<span style='color:#64748B;'>Judul</span><br/><b>" + r.title + " (" + r.id + ")</b><br/><br/>"
                + "<span style='color:#64748B;'>Lokasi</span><br/><b>" + r.location + "</b><br/><br/>"
                + "<span style='color:#64748B;'>Status Terakhir</span><br/><b>" + r.status + "</b>"
                + "</div></html>");

        timelineContainer.removeAll();
        for (int i = 0; i < r.history.size(); i++) {
            ReportModel.StatusLog log = r.history.get(i);
            timelineContainer.add(UIUtils.buildTimelineItem(
                    log.status,
                    log.timestamp,
                    log.actor,
                    log.note,
                    i == 0,
                    i == r.history.size() - 1
            ));
        }
        timelineContainer.revalidate();
        timelineContainer.repaint();
    }
}