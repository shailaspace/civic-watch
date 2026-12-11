import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class StatusUpdatePanel extends JPanel {
    private final ReportModel model;
    private final MainFrame mainFrame;

    private final JComboBox<String> reportSelector = new JComboBox<>();
    private final JLabel metaLbl = new JLabel();
    private final UIUtils.PillBadge currentBadge = new UIUtils.PillBadge("Menunggu");
    private final JComboBox<String> newStatusCombo = new JComboBox<>(new String[]{"Menunggu", "Diproses", "Selesai"});
    private final JTextField dateField = new JTextField("27 Nov 2026");
    private final JTextArea noteArea = new JTextArea(4, 24);
    private boolean syncing = false;

    public StatusUpdatePanel(ReportModel model, MainFrame mainFrame) {
        this.model = model;
        this.mainFrame = mainFrame;

        setLayout(new BorderLayout(0, 18));
        setBackground(LaporAdminApp.BG_APP);
        setBorder(new EmptyBorder(24, 28, 28, 28));

        JPanel head = new JPanel();
        head.setLayout(new BoxLayout(head, BoxLayout.Y_AXIS));
        head.setOpaque(false);

        JLabel title = new JLabel("Ubah Status Laporan");
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        JLabel sub = new JLabel("Perbarui status penanganan laporan");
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

        // Form Kiri
        gbc.gridx = 0;
        gbc.weightx = 0.62;
        gbc.insets = new Insets(0, 0, 0, 16);

        UIUtils.RoundedPanel formCard = new UIUtils.RoundedPanel(14, LaporAdminApp.BG_WHITE, LaporAdminApp.BORDER_COLOR);
        formCard.setLayout(new BoxLayout(formCard, BoxLayout.Y_AXIS));
        formCard.setBorder(new EmptyBorder(20, 22, 20, 22));

        reportSelector.setAlignmentX(Component.LEFT_ALIGNMENT);
        reportSelector.addActionListener(e -> {
            if (!syncing && reportSelector.getSelectedItem() != null) {
                String id = reportSelector.getSelectedItem().toString().split(" ")[0];
                mainFrame.openStatus(id);
            }
        });

        metaLbl.setFont(new Font("SansSerif", Font.PLAIN, 12));
        metaLbl.setForeground(LaporAdminApp.TEXT_MUTED);
        metaLbl.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel curRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        curRow.setOpaque(false);
        curRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        curRow.add(currentBadge);

        newStatusCombo.setAlignmentX(Component.LEFT_ALIGNMENT);
        dateField.setAlignmentX(Component.LEFT_ALIGNMENT);
        dateField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        dateField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(LaporAdminApp.BORDER_COLOR),
                new EmptyBorder(6, 10, 6, 10)
        ));

        noteArea.setLineWrap(true);
        noteArea.setWrapStyleWord(true);
        JScrollPane noteScroll = new JScrollPane(noteArea);
        noteScroll.setAlignmentX(Component.LEFT_ALIGNMENT);

        formCard.add(makeLbl("Pilih Laporan"));
        formCard.add(Box.createRigidArea(new Dimension(0, 6)));
        formCard.add(reportSelector);
        formCard.add(Box.createRigidArea(new Dimension(0, 6)));
        formCard.add(metaLbl);
        formCard.add(Box.createRigidArea(new Dimension(0, 14)));

        formCard.add(makeLbl("Status Saat Ini"));
        formCard.add(Box.createRigidArea(new Dimension(0, 6)));
        formCard.add(curRow);
        formCard.add(Box.createRigidArea(new Dimension(0, 14)));

        formCard.add(makeLbl("Status Baru"));
        formCard.add(Box.createRigidArea(new Dimension(0, 6)));
        formCard.add(newStatusCombo);
        formCard.add(Box.createRigidArea(new Dimension(0, 14)));

        formCard.add(makeLbl("Tanggal Pembaruan"));
        formCard.add(Box.createRigidArea(new Dimension(0, 6)));
        formCard.add(dateField);
        formCard.add(Box.createRigidArea(new Dimension(0, 14)));

        formCard.add(makeLbl("Catatan Penanganan"));
        formCard.add(Box.createRigidArea(new Dimension(0, 6)));
        formCard.add(noteScroll);
        formCard.add(Box.createRigidArea(new Dimension(0, 16)));

        JPanel btns = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        btns.setOpaque(false);
        btns.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton cancelBtn = UIUtils.createOutlineButton("Batal");
        cancelBtn.addActionListener(e -> refreshData());

        JButton saveBtn = UIUtils.createPrimaryButton("Simpan Status");
        saveBtn.addActionListener(e -> {
            ReportModel.DamageReport r = model.findById(mainFrame.getSelectedReportId());
            if (r != null) {
                model.updateReportStatus(
                        r,
                        newStatusCombo.getSelectedItem().toString(),
                        dateField.getText().trim(),
                        noteArea.getText().trim()
                );
                JOptionPane.showMessageDialog(this, "Status laporan " + r.id + " berhasil disimpan.");
                mainFrame.refreshAll();
            }
        });

        btns.add(cancelBtn);
        btns.add(saveBtn);
        formCard.add(btns);

        grid.add(formCard, gbc);

        // Panel Informasi Status Kanan
        gbc.gridx = 1;
        gbc.weightx = 0.38;
        gbc.insets = new Insets(0, 0, 0, 0);

        UIUtils.RoundedPanel infoCard = new UIUtils.RoundedPanel(14, LaporAdminApp.BG_WHITE, LaporAdminApp.BORDER_COLOR);
        infoCard.setLayout(new BoxLayout(infoCard, BoxLayout.Y_AXIS));
        infoCard.setBorder(new EmptyBorder(20, 22, 20, 22));

        JLabel infoHeading = new JLabel("Informasi Status");
        infoHeading.setFont(new Font("SansSerif", Font.BOLD, 16));
        infoHeading.setAlignmentX(Component.LEFT_ALIGNMENT);

        infoCard.add(infoHeading);
        infoCard.add(Box.createRigidArea(new Dimension(0, 16)));
        infoCard.add(buildStatusGuide("Menunggu", "Laporan menunggu verifikasi admin."));
        infoCard.add(Box.createRigidArea(new Dimension(0, 14)));
        infoCard.add(buildStatusGuide("Diproses", "Laporan telah diverifikasi dan sedang ditangani."));
        infoCard.add(Box.createRigidArea(new Dimension(0, 14)));
        infoCard.add(buildStatusGuide("Selesai", "Penanganan kerusakan telah selesai."));

        grid.add(infoCard, gbc);
        add(grid, BorderLayout.CENTER);
        refreshData();
    }

    private JPanel buildStatusGuide(String badgeText, String desc) {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setOpaque(false);
        p.setAlignmentX(Component.LEFT_ALIGNMENT);

        UIUtils.PillBadge b = new UIUtils.PillBadge(badgeText);
        b.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel d = new JLabel("<html><body style='width:240px;'>" + desc + "</body></html>");
        d.setFont(new Font("SansSerif", Font.PLAIN, 12));
        d.setForeground(LaporAdminApp.TEXT_SECONDARY);
        d.setAlignmentX(Component.LEFT_ALIGNMENT);

        p.add(b);
        p.add(Box.createRigidArea(new Dimension(0, 5)));
        p.add(d);
        return p;
    }

    private JLabel makeLbl(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("SansSerif", Font.BOLD, 13));
        l.setAlignmentX(Component.LEFT_ALIGNMENT);
        return l;
    }

    public void refreshData() {
        syncing = true;
        reportSelector.removeAllItems();
        // Default di PDF halaman Ubah Status menampilkan Lampu Jalan Mati #LPR-0020 jika baru masuk dari menu
        ReportModel.DamageReport r = model.findById(mainFrame.getSelectedReportId());
        for (ReportModel.DamageReport item : model.reports) {
            String label = item.id + "  " + item.title;
            reportSelector.addItem(label);
            if (r != null && item.id.equals(r.id)) {
                reportSelector.setSelectedItem(label);
            }
        }
        if (r != null) {
            metaLbl.setText("Lokasi: " + r.location + "  •  Dikirim: " + r.dateSubmitted);
            currentBadge.setStatusText(r.status);
            newStatusCombo.setSelectedItem("Menunggu".equals(r.status) ? "Diproses" : r.status);
            noteArea.setText("Laporan telah diverifikasi. Petugas akan memeriksa lampu di lokasi.");
        }
        syncing = false;
    }
}