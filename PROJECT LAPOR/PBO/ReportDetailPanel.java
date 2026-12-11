import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class ReportDetailPanel extends JPanel {
    private final ReportModel model;
    private final MainFrame mainFrame;

    private final JLabel reportTitleLbl = new JLabel();
    private final JLabel metaLbl = new JLabel();
    private final UIUtils.PillBadge statusBadge = new UIUtils.PillBadge("Selesai");
    private final JTextArea descArea = new JTextArea();
    private final JPanel statusTimelineBox = new JPanel();
    private final JLabel reporterNameLbl = new JLabel();
    private final JLabel reporterPhoneLbl = new JLabel();

    public ReportDetailPanel(ReportModel model, MainFrame mainFrame) {
        this.model = model;
        this.mainFrame = mainFrame;

        setLayout(new BorderLayout(0, 18));
        setBackground(LaporAdminApp.BG_APP);
        setBorder(new EmptyBorder(24, 28, 28, 28));

        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setOpaque(false);

        JLabel pageTitle = new JLabel("Detail Laporan");
        pageTitle.setFont(new Font("SansSerif", Font.BOLD, 22));
        pageTitle.setForeground(LaporAdminApp.TEXT_PRIMARY);
        topBar.add(pageTitle, BorderLayout.WEST);

        JButton backBtn = UIUtils.createOutlineButton("Kembali ke Daftar");
        backBtn.addActionListener(e -> mainFrame.navigateTo(MainFrame.ROUTE_ALL));
        topBar.add(backBtn, BorderLayout.EAST);

        add(topBar, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridBagLayout());
        grid.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.gridy = 0;
        gbc.weighty = 1.0;

        // Kolom Kiri (Foto Kerusakan + Informasi Laporan)
        gbc.gridx = 0;
        gbc.weightx = 0.60;
        gbc.insets = new Insets(0, 0, 0, 16);

        UIUtils.RoundedPanel leftCard = new UIUtils.RoundedPanel(14, LaporAdminApp.BG_WHITE, LaporAdminApp.BORDER_COLOR);
        leftCard.setLayout(new BorderLayout(0, 16));
        leftCard.setBorder(new EmptyBorder(20, 22, 20, 22));

        // Slot Foto Kerusakan seperti di PDF
        UIUtils.RoundedPanel photoBox = new UIUtils.RoundedPanel(12, LaporAdminApp.BG_SUBTLE, LaporAdminApp.BORDER_COLOR);
        photoBox.setPreferredSize(new Dimension(0, 210));
        photoBox.setLayout(new GridBagLayout());
        JLabel photoLbl = new JLabel("Foto Kerusakan");
        photoLbl.setFont(new Font("SansSerif", Font.BOLD, 14));
        photoLbl.setForeground(LaporAdminApp.TEXT_MUTED);
        photoBox.add(photoLbl);
        leftCard.add(photoBox, BorderLayout.NORTH);

        JPanel detailBody = new JPanel();
        detailBody.setLayout(new BoxLayout(detailBody, BoxLayout.Y_AXIS));
        detailBody.setOpaque(false);

        JPanel titleAndStatus = new JPanel(new BorderLayout());
        titleAndStatus.setOpaque(false);
        titleAndStatus.setAlignmentX(Component.LEFT_ALIGNMENT);
        reportTitleLbl.setFont(new Font("SansSerif", Font.BOLD, 18));
        titleAndStatus.add(reportTitleLbl, BorderLayout.WEST);
        titleAndStatus.add(statusBadge, BorderLayout.EAST);

        metaLbl.setFont(new Font("SansSerif", Font.PLAIN, 13));
        metaLbl.setForeground(LaporAdminApp.TEXT_MUTED);
        metaLbl.setAlignmentX(Component.LEFT_ALIGNMENT);

        descArea.setEditable(false);
        descArea.setLineWrap(true);
        descArea.setWrapStyleWord(true);
        descArea.setOpaque(false);
        descArea.setFont(new Font("SansSerif", Font.PLAIN, 13));
        descArea.setForeground(LaporAdminApp.TEXT_PRIMARY);
        descArea.setAlignmentX(Component.LEFT_ALIGNMENT);

        detailBody.add(titleAndStatus);
        detailBody.add(Box.createRigidArea(new Dimension(0, 8)));
        detailBody.add(metaLbl);
        detailBody.add(Box.createRigidArea(new Dimension(0, 14)));
        detailBody.add(descArea);

        leftCard.add(detailBody, BorderLayout.CENTER);
        grid.add(leftCard, gbc);

        // Kolom Kanan (Status Laporan + Informasi Pelapor + Pengelolaan Laporan)
        gbc.gridx = 1;
        gbc.weightx = 0.40;
        gbc.insets = new Insets(0, 0, 0, 0);

        JPanel rightCol = new JPanel();
        rightCol.setLayout(new BoxLayout(rightCol, BoxLayout.Y_AXIS));
        rightCol.setOpaque(false);

        // Kartu Status Laporan
        UIUtils.RoundedPanel statusCard = new UIUtils.RoundedPanel(14, LaporAdminApp.BG_WHITE, LaporAdminApp.BORDER_COLOR);
        statusCard.setLayout(new BorderLayout(0, 10));
        statusCard.setBorder(new EmptyBorder(16, 18, 16, 18));
        statusCard.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel stHeading = new JLabel("Status Laporan");
        stHeading.setFont(new Font("SansSerif", Font.BOLD, 15));
        statusTimelineBox.setLayout(new BoxLayout(statusTimelineBox, BoxLayout.Y_AXIS));
        statusTimelineBox.setOpaque(false);
        statusCard.add(stHeading, BorderLayout.NORTH);
        statusCard.add(statusTimelineBox, BorderLayout.CENTER);

        // Kartu Informasi Pelapor
        UIUtils.RoundedPanel reporterCard = new UIUtils.RoundedPanel(14, LaporAdminApp.BG_WHITE, LaporAdminApp.BORDER_COLOR);
        reporterCard.setLayout(new BoxLayout(reporterCard, BoxLayout.Y_AXIS));
        reporterCard.setBorder(new EmptyBorder(16, 18, 16, 18));
        reporterCard.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel repTitle = new JLabel("Informasi Pelapor");
        repTitle.setFont(new Font("SansSerif", Font.BOLD, 15));
        reporterNameLbl.setFont(new Font("SansSerif", Font.BOLD, 13));
        reporterPhoneLbl.setFont(new Font("SansSerif", Font.PLAIN, 13));
        reporterPhoneLbl.setForeground(LaporAdminApp.TEXT_MUTED);

        reporterCard.add(repTitle);
        reporterCard.add(Box.createRigidArea(new Dimension(0, 8)));
        reporterCard.add(reporterNameLbl);
        reporterCard.add(Box.createRigidArea(new Dimension(0, 3)));
        reporterCard.add(reporterPhoneLbl);

        // Kartu Pengelolaan Laporan
        UIUtils.RoundedPanel manageCard = new UIUtils.RoundedPanel(14, LaporAdminApp.BG_WHITE, LaporAdminApp.BORDER_COLOR);
        manageCard.setLayout(new BorderLayout(0, 12));
        manageCard.setBorder(new EmptyBorder(16, 18, 16, 18));
        manageCard.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel manageTop = new JPanel();
        manageTop.setLayout(new BoxLayout(manageTop, BoxLayout.Y_AXIS));
        manageTop.setOpaque(false);
        JLabel mTitle = new JLabel("Pengelolaan Laporan");
        mTitle.setFont(new Font("SansSerif", Font.BOLD, 15));
        JLabel mSub = new JLabel("Penilaian dan prioritas telah tersedia untuk laporan ini.");
        mSub.setFont(new Font("SansSerif", Font.PLAIN, 12));
        mSub.setForeground(LaporAdminApp.TEXT_MUTED);
        manageTop.add(mTitle);
        manageTop.add(Box.createRigidArea(new Dimension(0, 4)));
        manageTop.add(mSub);

        JPanel btnGrid = new JPanel(new GridLayout(2, 2, 8, 8));
        btnGrid.setOpaque(false);

        JButton b1 = UIUtils.createOutlineButton("Lihat Penilaian");
        b1.addActionListener(e -> mainFrame.openAssessment(mainFrame.getSelectedReportId()));
        JButton b2 = UIUtils.createOutlineButton("Lihat Riwayat");
        b2.addActionListener(e -> mainFrame.openHistory(mainFrame.getSelectedReportId()));
        JButton b3 = UIUtils.createPrimaryButton("Ubah Status");
        b3.addActionListener(e -> mainFrame.openStatus(mainFrame.getSelectedReportId()));
        JButton b4 = UIUtils.createOutlineButton("Lihat Prioritas");
        b4.addActionListener(e -> mainFrame.navigateTo(MainFrame.ROUTE_PRIORITY));

        btnGrid.add(b1);
        btnGrid.add(b2);
        btnGrid.add(b3);
        btnGrid.add(b4);

        manageCard.add(manageTop, BorderLayout.NORTH);
        manageCard.add(btnGrid, BorderLayout.SOUTH);

        rightCol.add(statusCard);
        rightCol.add(Box.createRigidArea(new Dimension(0, 12)));
        rightCol.add(reporterCard);
        rightCol.add(Box.createRigidArea(new Dimension(0, 12)));
        rightCol.add(manageCard);

        grid.add(rightCol, gbc);
        add(grid, BorderLayout.CENTER);
        refreshData();
    }

    public void refreshData() {
        ReportModel.DamageReport r = model.findById(mainFrame.getSelectedReportId());
        if (r == null) return;

        reportTitleLbl.setText(r.title + "  " + r.id);
        statusBadge.setStatusText(r.status);
        metaLbl.setText("Kategori: " + r.category + "   •   Lokasi: " + r.location + "   •   Dikirim: " + r.dateSubmitted);
        descArea.setText(r.description);
        reporterNameLbl.setText(r.reporterName);
        reporterPhoneLbl.setText(r.reporterPhone);

        statusTimelineBox.removeAll();
        // Urutan timeline pada Detail Laporan PDF: Menunggu Verifikasi -> Dalam Pengerjaan -> Selesai
        int n = r.history.size();
        for (int i = n - 1; i >= 0; i--) {
            ReportModel.StatusLog log = r.history.get(i);
            boolean first = (i == n - 1);
            boolean last = (i == 0);
            statusTimelineBox.add(UIUtils.buildTimelineItem(log.status, log.timestamp, null, null, first, last));
        }
        statusTimelineBox.revalidate();
        statusTimelineBox.repaint();
    }
}