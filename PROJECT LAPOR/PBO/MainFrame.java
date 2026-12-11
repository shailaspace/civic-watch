import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.Map;

public class MainFrame extends JFrame {
    public static final String ROUTE_DASHBOARD = "dashboard";
    public static final String ROUTE_ALL = "all_reports";
    public static final String ROUTE_DETAIL = "detail";
    public static final String ROUTE_ASSESSMENT = "assessment";
    public static final String ROUTE_PRIORITY = "priority";
    public static final String ROUTE_STATUS = "status_update";
    public static final String ROUTE_HISTORY = "history";
    public static final String ROUTE_STATS = "statistics";

    private final ReportModel model;
    private final CardLayout cardLayout = new CardLayout();
    private final JPanel contentArea = new JPanel(cardLayout);
    private final Map<String, JButton> navItems = new LinkedHashMap<>();

    private final DashboardPanel dashboardPanel;
    private final AllReportsPanel allReportsPanel;
    private final ReportDetailPanel detailPanel;
    private final AssessmentPanel assessmentPanel;
    private final PriorityPanel priorityPanel;
    private final StatusUpdatePanel statusUpdatePanel;
    private final HistoryPanel historyPanel;
    private final StatisticsPanel statisticsPanel;

    private String selectedReportId = "#LPR-0021";

    public MainFrame(ReportModel model) {
        this.model = model;
        setTitle("! LAPOR! — Admin Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1280, 820);
        setMinimumSize(new Dimension(1100, 720));
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(LaporAdminApp.BG_APP);

        root.add(buildSidebar(), BorderLayout.WEST);

        JPanel rightWrapper = new JPanel(new BorderLayout());
        rightWrapper.setBackground(LaporAdminApp.BG_APP);
        rightWrapper.add(buildHeader(), BorderLayout.NORTH);

        dashboardPanel = new DashboardPanel(model, this);
        allReportsPanel = new AllReportsPanel(model, this);
        detailPanel = new ReportDetailPanel(model, this);
        assessmentPanel = new AssessmentPanel(model, this);
        priorityPanel = new PriorityPanel(model, this);
        statusUpdatePanel = new StatusUpdatePanel(model, this);
        historyPanel = new HistoryPanel(model, this);
        statisticsPanel = new StatisticsPanel(model, this);

        contentArea.setBackground(LaporAdminApp.BG_APP);
        contentArea.add(dashboardPanel, ROUTE_DASHBOARD);
        contentArea.add(allReportsPanel, ROUTE_ALL);
        contentArea.add(detailPanel, ROUTE_DETAIL);
        contentArea.add(assessmentPanel, ROUTE_ASSESSMENT);
        contentArea.add(priorityPanel, ROUTE_PRIORITY);
        contentArea.add(statusUpdatePanel, ROUTE_STATUS);
        contentArea.add(historyPanel, ROUTE_HISTORY);
        contentArea.add(statisticsPanel, ROUTE_STATS);

        JScrollPane mainScroll = new JScrollPane(contentArea);
        mainScroll.setBorder(null);
        mainScroll.getVerticalScrollBar().setUnitIncrement(16);
        rightWrapper.add(mainScroll, BorderLayout.CENTER);

        root.add(rightWrapper, BorderLayout.CENTER);
        setContentPane(root);
        navigateTo(ROUTE_DASHBOARD);
    }

    private JPanel buildSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setPreferredSize(new Dimension(235, 0));
        sidebar.setBackground(LaporAdminApp.BG_WHITE);
        sidebar.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, LaporAdminApp.BORDER_COLOR));

        JPanel brandPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 20));
        brandPanel.setBackground(LaporAdminApp.BG_WHITE);
        brandPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 68));

        JLabel brand = new JLabel("! LAPOR!");
        brand.setFont(new Font("SansSerif", Font.BOLD, 20));
        brand.setForeground(LaporAdminApp.BRAND_PINK);
        brandPanel.add(brand);
        sidebar.add(brandPanel);
        sidebar.add(Box.createRigidArea(new Dimension(0, 6)));

        addMenuButton(sidebar, "Dashboard", ROUTE_DASHBOARD);
        addMenuButton(sidebar, "Semua Laporan", ROUTE_ALL);
        addMenuButton(sidebar, "Penilaian Kerusakan", ROUTE_ASSESSMENT);
        addMenuButton(sidebar, "Prioritas Laporan", ROUTE_PRIORITY);
        addMenuButton(sidebar, "Ubah Status", ROUTE_STATUS);
        addMenuButton(sidebar, "Riwayat Laporan", ROUTE_HISTORY);
        addMenuButton(sidebar, "Statistik", ROUTE_STATS);

        sidebar.add(Box.createVerticalGlue());

        JButton exitBtn = new JButton("Keluar");
        exitBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        exitBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        exitBtn.setHorizontalAlignment(SwingConstants.LEFT);
        exitBtn.setBorder(new EmptyBorder(10, 22, 10, 20));
        exitBtn.setBackground(LaporAdminApp.BG_WHITE);
        exitBtn.setForeground(new Color(185, 28, 28));
        exitBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
        exitBtn.setFocusPainted(false);
        exitBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        exitBtn.addActionListener(e -> {
            int res = JOptionPane.showConfirmDialog(this, "Keluar dari aplikasi admin LAPOR!?", "Keluar", JOptionPane.YES_NO_OPTION);
            if (res == JOptionPane.YES_OPTION) dispose();
        });
        sidebar.add(exitBtn);
        sidebar.add(Box.createRigidArea(new Dimension(0, 14)));

        return sidebar;
    }

    private void addMenuButton(JPanel sidebar, String text, String route) {
        JButton btn = new JButton(text);
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setBorder(new EmptyBorder(10, 22, 10, 16));
        btn.setBackground(LaporAdminApp.BG_WHITE);
        btn.setForeground(LaporAdminApp.TEXT_SECONDARY);
        btn.setFont(new Font("SansSerif", Font.PLAIN, 13));
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.addActionListener(e -> navigateTo(route));

        navItems.put(route, btn);
        sidebar.add(btn);
        sidebar.add(Box.createRigidArea(new Dimension(0, 2)));
    }

    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(LaporAdminApp.BG_WHITE);
        header.setPreferredSize(new Dimension(0, 62));
        header.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, LaporAdminApp.BORDER_COLOR),
                new EmptyBorder(0, 28, 0, 28)
        ));

        JPanel adminChip = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 13));
        adminChip.setOpaque(false);

        JLabel avatar = new JLabel("N", SwingConstants.CENTER) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(LaporAdminApp.BRAND_PINK_SOFT);
                g2.fillOval(0, 0, getWidth(), getHeight());
                g2.dispose();
                super.paintComponent(g);
            }
        };
        avatar.setPreferredSize(new Dimension(34, 34));
        avatar.setFont(new Font("SansSerif", Font.BOLD, 14));
        avatar.setForeground(LaporAdminApp.BRAND_PINK);

        JLabel nameLbl = new JLabel(model.adminName);
        nameLbl.setFont(new Font("SansSerif", Font.BOLD, 13));
        nameLbl.setForeground(LaporAdminApp.TEXT_PRIMARY);

        adminChip.add(avatar);
        adminChip.add(nameLbl);
        header.add(adminChip, BorderLayout.EAST);

        return header;
    }

    public String getSelectedReportId() {
        return selectedReportId;
    }

    public void openDetail(String id) {
        this.selectedReportId = id;
        navigateTo(ROUTE_DETAIL);
    }

    public void openAssessment(String id) {
        this.selectedReportId = id;
        navigateTo(ROUTE_ASSESSMENT);
    }

    public void openStatus(String id) {
        this.selectedReportId = id;
        navigateTo(ROUTE_STATUS);
    }

    public void openHistory(String id) {
        this.selectedReportId = id;
        navigateTo(ROUTE_HISTORY);
    }

    public void refreshAll() {
        dashboardPanel.refreshData();
        allReportsPanel.refreshData();
        detailPanel.refreshData();
        assessmentPanel.refreshData();
        priorityPanel.refreshData();
        statusUpdatePanel.refreshData();
        historyPanel.refreshData();
        statisticsPanel.refreshData();
    }

    public void navigateTo(String route) {
        refreshAll();
        for (Map.Entry<String, JButton> entry : navItems.entrySet()) {
            boolean active = entry.getKey().equals(route)
                    || (route.equals(ROUTE_DETAIL) && entry.getKey().equals(ROUTE_ALL));
            JButton b = entry.getValue();
            b.setBackground(active ? LaporAdminApp.BRAND_PINK_SOFT : LaporAdminApp.BG_WHITE);
            b.setForeground(active ? LaporAdminApp.BRAND_PINK : LaporAdminApp.TEXT_SECONDARY);
            b.setFont(new Font("SansSerif", active ? Font.BOLD : Font.PLAIN, 13));
        }
        cardLayout.show(contentArea, route);
    }
}