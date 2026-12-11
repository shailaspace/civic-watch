import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class AllReportsPanel extends JPanel {
    private final ReportModel model;
    private final MainFrame mainFrame;

    private final JTextField searchInput = new JTextField();
    private final JPanel rowsContainer = new JPanel();
    private final JLabel footerCountLbl = new JLabel();

    public AllReportsPanel(ReportModel model, MainFrame mainFrame) {
        this.model = model;
        this.mainFrame = mainFrame;

        setLayout(new BorderLayout(0, 18));
        setBackground(LaporAdminApp.BG_APP);
        setBorder(new EmptyBorder(24, 28, 28, 28));

        JPanel top = new JPanel(new BorderLayout(16, 0));
        top.setOpaque(false);

        JPanel titles = new JPanel();
        titles.setLayout(new BoxLayout(titles, BoxLayout.Y_AXIS));
        titles.setOpaque(false);

        JLabel title = new JLabel("Semua Laporan");
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        title.setForeground(LaporAdminApp.TEXT_PRIMARY);

        JLabel sub = new JLabel("Daftar semua laporan kerusakan yang masuk");
        sub.setFont(new Font("SansSerif", Font.PLAIN, 13));
        sub.setForeground(LaporAdminApp.TEXT_MUTED);

        titles.add(title);
        titles.add(Box.createRigidArea(new Dimension(0, 3)));
        titles.add(sub);
        top.add(titles, BorderLayout.WEST);

        JPanel searchWrap = new JPanel(new BorderLayout(8, 0));
        searchWrap.setOpaque(false);
        searchInput.setPreferredSize(new Dimension(260, 36));
        searchInput.setToolTipText("Cari laporan...");
        searchInput.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(LaporAdminApp.BORDER_COLOR),
                new EmptyBorder(6, 10, 6, 10)
        ));
        searchInput.addActionListener(e -> refreshData());

        JButton cariBtn = UIUtils.createPrimaryButton("Cari");
        cariBtn.addActionListener(e -> refreshData());

        searchWrap.add(searchInput, BorderLayout.CENTER);
        searchWrap.add(cariBtn, BorderLayout.EAST);
        top.add(searchWrap, BorderLayout.EAST);

        add(top, BorderLayout.NORTH);

        UIUtils.RoundedPanel tableCard = new UIUtils.RoundedPanel(14, LaporAdminApp.BG_WHITE, LaporAdminApp.BORDER_COLOR);
        tableCard.setLayout(new BorderLayout());
        tableCard.setBorder(new EmptyBorder(16, 20, 16, 20));

        JPanel headerRow = new JPanel(new GridLayout(1, 5, 10, 0));
        headerRow.setOpaque(false);
        headerRow.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, LaporAdminApp.BORDER_COLOR),
                new EmptyBorder(0, 6, 10, 6)
        ));
        for (String h : new String[]{"Judul", "Alamat", "Tanggal", "Status", "Aksi"}) {
            JLabel hl = new JLabel(h);
            hl.setFont(new Font("SansSerif", Font.BOLD, 12));
            hl.setForeground(LaporAdminApp.TEXT_MUTED);
            headerRow.add(hl);
        }
        tableCard.add(headerRow, BorderLayout.NORTH);

        rowsContainer.setLayout(new BoxLayout(rowsContainer, BoxLayout.Y_AXIS));
        rowsContainer.setOpaque(false);
        tableCard.add(rowsContainer, BorderLayout.CENTER);

        JPanel footer = new JPanel(new BorderLayout());
        footer.setOpaque(false);
        footer.setBorder(new EmptyBorder(14, 4, 2, 4));
        footerCountLbl.setFont(new Font("SansSerif", Font.PLAIN, 12));
        footerCountLbl.setForeground(LaporAdminApp.TEXT_MUTED);
        footer.add(footerCountLbl, BorderLayout.WEST);

        JPanel pagination = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        pagination.setOpaque(false);
        JButton prevBtn = UIUtils.createOutlineButton("Sebelumnya");
        JButton nextBtn = UIUtils.createOutlineButton("Berikutnya");
        pagination.add(prevBtn);
        pagination.add(nextBtn);
        footer.add(pagination, BorderLayout.EAST);

        tableCard.add(footer, BorderLayout.SOUTH);
        add(tableCard, BorderLayout.CENTER);

        refreshData();
    }

    public void refreshData() {
        String q = searchInput.getText().trim().toLowerCase();
        List<ReportModel.DamageReport> ordered = new ArrayList<>();
        // Urutan tampilan PDF halaman "Semua Laporan": Plafon Bocor, Jalan Berlubang, Lampu Jalan Mati, Pipa Air Pecah, Pagar Roboh
        String[] pdfOrder = {"#LPR-0022", "#LPR-0021", "#LPR-0020", "#LPR-0019", "#LPR-0018"};
        for (String id : pdfOrder) {
            ReportModel.DamageReport r = model.findById(id);
            if (r != null) ordered.add(r);
        }

        rowsContainer.removeAll();
        int shown = 0;
        for (ReportModel.DamageReport r : ordered) {
            if (!q.isEmpty() && !r.title.toLowerCase().contains(q) && !r.location.toLowerCase().contains(q) && !r.status.toLowerCase().contains(q)) {
                continue;
            }
            rowsContainer.add(buildTableRow(r));
            shown++;
        }
        footerCountLbl.setText("Menampilkan " + shown + " dari " + model.totalReportsCount + " laporan");
        rowsContainer.revalidate();
        rowsContainer.repaint();
    }

    private JPanel buildTableRow(ReportModel.DamageReport r) {
        JPanel row = new JPanel(new GridLayout(1, 5, 10, 0));
        row.setOpaque(false);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 52));
        row.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, LaporAdminApp.BORDER_COLOR),
                new EmptyBorder(10, 6, 10, 6)
        ));

        JLabel titleLbl = new JLabel(r.title);
        titleLbl.setFont(new Font("SansSerif", Font.BOLD, 13));
        titleLbl.setForeground(LaporAdminApp.TEXT_PRIMARY);

        JLabel addrLbl = new JLabel(r.location);
        addrLbl.setFont(new Font("SansSerif", Font.PLAIN, 13));
        addrLbl.setForeground(LaporAdminApp.TEXT_SECONDARY);

        JLabel dateLbl = new JLabel(r.dateSubmitted);
        dateLbl.setFont(new Font("SansSerif", Font.PLAIN, 13));
        dateLbl.setForeground(LaporAdminApp.TEXT_SECONDARY);

        JPanel badgeWrap = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 2));
        badgeWrap.setOpaque(false);
        badgeWrap.add(new UIUtils.PillBadge(r.status));

        JPanel actionWrap = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        actionWrap.setOpaque(false);
        JButton lihatBtn = UIUtils.createOutlineButton("Lihat");
        lihatBtn.addActionListener(e -> mainFrame.openDetail(r.id));
        actionWrap.add(lihatBtn);

        row.add(titleLbl);
        row.add(addrLbl);
        row.add(dateLbl);
        row.add(badgeWrap);
        row.add(actionWrap);
        return row;
    }
}