import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class DashboardPanel extends JPanel {
    private final ReportModel model;
    private final MainFrame mainFrame;

    private final JLabel totalLbl = new JLabel();
    private final JLabel doneLbl = new JLabel();
    private final JLabel procLbl = new JLabel();
    private final JPanel recentListContainer = new JPanel();

    public DashboardPanel(ReportModel model, MainFrame mainFrame) {
        this.model = model;
        this.mainFrame = mainFrame;

        setLayout(new BorderLayout(0, 18));
        setBackground(LaporAdminApp.BG_APP);
        setBorder(new EmptyBorder(24, 28, 28, 28));

        JPanel northWrap = new JPanel();
        northWrap.setLayout(new BoxLayout(northWrap, BoxLayout.Y_AXIS));
        northWrap.setOpaque(false);

        JPanel headRow = new JPanel(new BorderLayout());
        headRow.setOpaque(false);
        headRow.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel titles = new JPanel();
        titles.setLayout(new BoxLayout(titles, BoxLayout.Y_AXIS));
        titles.setOpaque(false);

        JLabel title = new JLabel("Dashboard");
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        title.setForeground(LaporAdminApp.TEXT_PRIMARY);

        JLabel sub = new JLabel("Ringkasan seluruh laporan masuk");
        sub.setFont(new Font("SansSerif", Font.PLAIN, 13));
        sub.setForeground(LaporAdminApp.TEXT_MUTED);

        titles.add(title);
        titles.add(Box.createRigidArea(new Dimension(0, 3)));
        titles.add(sub);
        headRow.add(titles, BorderLayout.WEST);

        northWrap.add(headRow);
        northWrap.add(Box.createRigidArea(new Dimension(0, 16)));

        UIUtils.RoundedPanel welcomeCard = new UIUtils.RoundedPanel(14, LaporAdminApp.BG_WHITE, LaporAdminApp.BORDER_COLOR);
        welcomeCard.setLayout(new BorderLayout(16, 0));
        welcomeCard.setBorder(new EmptyBorder(20, 22, 20, 22));
        welcomeCard.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel greetLeft = new JPanel();
        greetLeft.setLayout(new BoxLayout(greetLeft, BoxLayout.Y_AXIS));
        greetLeft.setOpaque(false);

        JLabel haloLbl = new JLabel("Halo, [Nama]!");
        haloLbl.setFont(new Font("SansSerif", Font.BOLD, 18));
        haloLbl.setForeground(LaporAdminApp.TEXT_PRIMARY);

        JLabel warmLbl = new JLabel("Sambutan hangat, [Nama]! Pantau dan kelola laporan kerusakan hari ini.");
        warmLbl.setFont(new Font("SansSerif", Font.PLAIN, 13));
        warmLbl.setForeground(LaporAdminApp.TEXT_MUTED);

        greetLeft.add(haloLbl);
        greetLeft.add(Box.createRigidArea(new Dimension(0, 5)));
        greetLeft.add(warmLbl);

        JButton allBtn = UIUtils.createPrimaryButton("Lihat Semua Laporan");
        allBtn.addActionListener(e -> mainFrame.navigateTo(MainFrame.ROUTE_ALL));

        JPanel btnWrap = new JPanel(new GridBagLayout());
        btnWrap.setOpaque(false);
        btnWrap.add(allBtn);

        welcomeCard.add(greetLeft, BorderLayout.CENTER);
        welcomeCard.add(btnWrap, BorderLayout.EAST);

        northWrap.add(welcomeCard);
        northWrap.add(Box.createRigidArea(new Dimension(0, 16)));

        JPanel kpiGrid = new JPanel(new GridLayout(1, 3, 16, 0));
        kpiGrid.setOpaque(false);
        kpiGrid.setAlignmentX(Component.LEFT_ALIGNMENT);
        kpiGrid.add(buildKpiCard("Laporan", totalLbl));
        kpiGrid.add(buildKpiCard("Selesai", doneLbl));
        kpiGrid.add(buildKpiCard("Diproses", procLbl));

        northWrap.add(kpiGrid);
        add(northWrap, BorderLayout.NORTH);

        UIUtils.RoundedPanel recentCard = new UIUtils.RoundedPanel(14, LaporAdminApp.BG_WHITE, LaporAdminApp.BORDER_COLOR);
        recentCard.setLayout(new BorderLayout(0, 14));
        recentCard.setBorder(new EmptyBorder(20, 22, 20, 22));

        JLabel recentTitle = new JLabel("Laporan Terbaru");
        recentTitle.setFont(new Font("SansSerif", Font.BOLD, 16));
        recentTitle.setForeground(LaporAdminApp.TEXT_PRIMARY);
        recentCard.add(recentTitle, BorderLayout.NORTH);

        recentListContainer.setLayout(new BoxLayout(recentListContainer, BoxLayout.Y_AXIS));
        recentListContainer.setOpaque(false);
        recentCard.add(recentListContainer, BorderLayout.CENTER);

        add(recentCard, BorderLayout.CENTER);
        refreshData();
    }

    private JPanel buildKpiCard(String title, JLabel valLbl) {
        UIUtils.RoundedPanel card = new UIUtils.RoundedPanel(14, LaporAdminApp.BG_WHITE, LaporAdminApp.BORDER_COLOR);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(18, 20, 18, 20));

        JLabel t = new JLabel(title);
        t.setFont(new Font("SansSerif", Font.PLAIN, 13));
        t.setForeground(LaporAdminApp.TEXT_MUTED);

        valLbl.setFont(new Font("SansSerif", Font.BOLD, 28));
        valLbl.setForeground(LaporAdminApp.TEXT_PRIMARY);

        card.add(t);
        card.add(Box.createRigidArea(new Dimension(0, 6)));
        card.add(valLbl);
        return card;
    }

    public void refreshData() {
        totalLbl.setText(String.valueOf(model.totalReportsCount));
        doneLbl.setText(String.valueOf(model.completedCount));
        procLbl.setText(String.valueOf(model.inProgressCount));

        recentListContainer.removeAll();
        int count = Math.min(4, model.reports.size());
        for (int i = 0; i < count; i++) {
            ReportModel.DamageReport r = model.reports.get(i);
            recentListContainer.add(buildRecentRow(r, i < count - 1));
        }
        recentListContainer.revalidate();
        recentListContainer.repaint();
    }

    private JPanel buildRecentRow(ReportModel.DamageReport r, boolean hasDivider) {
        JPanel row = new JPanel(new BorderLayout(12, 0));
        row.setOpaque(false);
        row.setBorder(BorderFactory.createCompoundBorder(
                hasDivider ? BorderFactory.createMatteBorder(0, 0, 1, 0, LaporAdminApp.BORDER_COLOR) : BorderFactory.createEmptyBorder(),
                new EmptyBorder(12, 4, 12, 4)
        ));
        row.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        row.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                mainFrame.openDetail(r.id);
            }
        });

        JPanel left = new JPanel();
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        left.setOpaque(false);

        JLabel title = new JLabel(r.title);
        title.setFont(new Font("SansSerif", Font.BOLD, 14));
        title.setForeground(LaporAdminApp.TEXT_PRIMARY);

        JLabel loc = new JLabel(r.location);
        loc.setFont(new Font("SansSerif", Font.PLAIN, 12));
        loc.setForeground(LaporAdminApp.TEXT_MUTED);

        left.add(title);
        left.add(Box.createRigidArea(new Dimension(0, 3)));
        left.add(loc);

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 14, 4));
        right.setOpaque(false);

        JLabel date = new JLabel(r.dateSubmitted);
        date.setFont(new Font("SansSerif", Font.PLAIN, 12));
        date.setForeground(LaporAdminApp.TEXT_MUTED);

        UIUtils.PillBadge badge = new UIUtils.PillBadge(r.status);

        right.add(date);
        right.add(badge);

        row.add(left, BorderLayout.WEST);
        row.add(right, BorderLayout.EAST);
        return row;
    }
}