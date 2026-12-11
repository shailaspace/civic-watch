import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class AssessmentPanel extends JPanel {
    private final ReportModel model;
    private final MainFrame mainFrame;

    private final JComboBox<String> reportCombo = new JComboBox<>();
    private final JLabel selectedMetaLbl = new JLabel();
    private final JComboBox<String> damageCombo = new JComboBox<>(new String[]{
            "1 - Sangat Ringan (1 dari 5)",
            "2 - Ringan (2 dari 5)",
            "3 - Sedang (3 dari 5)",
            "4 - Cukup Berat (4 dari 5)",
            "5 - Berat (5 dari 5)"
    });
    private final JComboBox<String> impactCombo = new JComboBox<>(new String[]{
            "1 - Sangat Rendah (1 dari 5)",
            "2 - Rendah (2 dari 5)",
            "3 - Sedang (3 dari 5)",
            "4 - Tinggi (4 dari 5)",
            "5 - Sangat tinggi (5 dari 5)"
    });
    private final JComboBox<String> urgencyCombo = new JComboBox<>(new String[]{
            "1 - Sangat Rendah (1 dari 5)",
            "2 - Rendah (2 dari 5)",
            "3 - Sedang (3 dari 5)",
            "4 - Tinggi (4 dari 5)",
            "5 - Mendesak (5 dari 5)"
    });
    private final JTextArea noteArea = new JTextArea(4, 24);

    private final JLabel bigScoreLbl = new JLabel();
    private final UIUtils.PillBadge prioBadge = new UIUtils.PillBadge("Tinggi");
    private final JLabel totalPointsLbl = new JLabel();
    private final JLabel formulaLbl = new JLabel();
    private boolean syncing = false;

    public AssessmentPanel(ReportModel model, MainFrame mainFrame) {
        this.model = model;
        this.mainFrame = mainFrame;

        setLayout(new BorderLayout(0, 18));
        setBackground(LaporAdminApp.BG_APP);
        setBorder(new EmptyBorder(24, 28, 28, 28));

        JPanel head = new JPanel();
        head.setLayout(new BoxLayout(head, BoxLayout.Y_AXIS));
        head.setOpaque(false);

        JLabel title = new JLabel("Penilaian Kerusakan");
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        JLabel sub = new JLabel("Berikan penilaian tingkat kerusakan laporan");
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

        reportCombo.setAlignmentX(Component.LEFT_ALIGNMENT);
        reportCombo.addActionListener(e -> {
            if (!syncing && reportCombo.getSelectedItem() != null) {
                String id = reportCombo.getSelectedItem().toString().split(" ")[0];
                mainFrame.openAssessment(id);
            }
        });

        selectedMetaLbl.setFont(new Font("SansSerif", Font.PLAIN, 12));
        selectedMetaLbl.setForeground(LaporAdminApp.TEXT_MUTED);
        selectedMetaLbl.setAlignmentX(Component.LEFT_ALIGNMENT);

        formCard.add(makeLabel("Pilih Laporan"));
        formCard.add(Box.createRigidArea(new Dimension(0, 6)));
        formCard.add(reportCombo);
        formCard.add(Box.createRigidArea(new Dimension(0, 6)));
        formCard.add(selectedMetaLbl);
        formCard.add(Box.createRigidArea(new Dimension(0, 14)));

        damageCombo.setAlignmentX(Component.LEFT_ALIGNMENT);
        impactCombo.setAlignmentX(Component.LEFT_ALIGNMENT);
        urgencyCombo.setAlignmentX(Component.LEFT_ALIGNMENT);

        damageCombo.addActionListener(e -> updateLiveSummary());
        impactCombo.addActionListener(e -> updateLiveSummary());
        urgencyCombo.addActionListener(e -> updateLiveSummary());

        formCard.add(makeLabel("Tingkat Kerusakan"));
        formCard.add(Box.createRigidArea(new Dimension(0, 6)));
        formCard.add(damageCombo);
        formCard.add(Box.createRigidArea(new Dimension(0, 12)));

        formCard.add(makeLabel("Dampak terhadap Pengguna"));
        formCard.add(Box.createRigidArea(new Dimension(0, 6)));
        formCard.add(impactCombo);
        formCard.add(Box.createRigidArea(new Dimension(0, 12)));

        formCard.add(makeLabel("Urgensi Penanganan"));
        formCard.add(Box.createRigidArea(new Dimension(0, 6)));
        formCard.add(urgencyCombo);
        formCard.add(Box.createRigidArea(new Dimension(0, 12)));

        formCard.add(makeLabel("Catatan Penilaian"));
        formCard.add(Box.createRigidArea(new Dimension(0, 6)));
        noteArea.setLineWrap(true);
        noteArea.setWrapStyleWord(true);
        JScrollPane noteScroll = new JScrollPane(noteArea);
        noteScroll.setAlignmentX(Component.LEFT_ALIGNMENT);
        formCard.add(noteScroll);
        formCard.add(Box.createRigidArea(new Dimension(0, 16)));

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        btnRow.setOpaque(false);
        btnRow.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton cancelBtn = UIUtils.createOutlineButton("Batal");
        cancelBtn.addActionListener(e -> refreshData());

        JButton saveBtn = UIUtils.createPrimaryButton("Simpan Penilaian");
        saveBtn.addActionListener(e -> {
            ReportModel.DamageReport r = model.findById(mainFrame.getSelectedReportId());
            if (r != null) {
                r.damageLevel = damageCombo.getSelectedIndex() + 1;
                r.userImpact = impactCombo.getSelectedIndex() + 1;
                r.urgencyLevel = urgencyCombo.getSelectedIndex() + 1;
                r.assessmentNote = noteArea.getText().trim();
                r.recalculatePriorityScore();
                JOptionPane.showMessageDialog(this, "Penilaian berhasil disimpan! Skor Prioritas: " + r.priorityScore);
                mainFrame.refreshAll();
            }
        });

        btnRow.add(cancelBtn);
        btnRow.add(saveBtn);
        formCard.add(btnRow);

        grid.add(formCard, gbc);

        // Ringkasan Kanan
        gbc.gridx = 1;
        gbc.weightx = 0.38;
        gbc.insets = new Insets(0, 0, 0, 0);

        UIUtils.RoundedPanel sumCard = new UIUtils.RoundedPanel(14, LaporAdminApp.BG_WHITE, LaporAdminApp.BORDER_COLOR);
        sumCard.setLayout(new BoxLayout(sumCard, BoxLayout.Y_AXIS));
        sumCard.setBorder(new EmptyBorder(20, 22, 20, 22));

        JLabel sumHeading = new JLabel("Ringkasan Penilaian");
        sumHeading.setFont(new Font("SansSerif", Font.BOLD, 16));
        sumHeading.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subTitle = new JLabel("Skor Prioritas");
        subTitle.setForeground(LaporAdminApp.TEXT_MUTED);
        subTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel scoreLine = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        scoreLine.setOpaque(false);
        scoreLine.setAlignmentX(Component.LEFT_ALIGNMENT);
        bigScoreLbl.setFont(new Font("SansSerif", Font.BOLD, 34));
        JLabel outOf100 = new JLabel("dari 100");
        outOf100.setForeground(LaporAdminApp.TEXT_MUTED);
        scoreLine.add(bigScoreLbl);
        scoreLine.add(prioBadge);
        scoreLine.add(outOf100);

        totalPointsLbl.setFont(new Font("SansSerif", Font.BOLD, 13));
        totalPointsLbl.setAlignmentX(Component.LEFT_ALIGNMENT);

        formulaLbl.setFont(new Font("SansSerif", Font.PLAIN, 12));
        formulaLbl.setForeground(LaporAdminApp.TEXT_MUTED);
        formulaLbl.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel scaleInfo = new JLabel("Skala penilaian 1–5.");
        scaleInfo.setFont(new Font("SansSerif", Font.PLAIN, 12));
        scaleInfo.setForeground(LaporAdminApp.TEXT_MUTED);
        scaleInfo.setAlignmentX(Component.LEFT_ALIGNMENT);

        sumCard.add(sumHeading);
        sumCard.add(Box.createRigidArea(new Dimension(0, 14)));
        sumCard.add(subTitle);
        sumCard.add(Box.createRigidArea(new Dimension(0, 6)));
        sumCard.add(scoreLine);
        sumCard.add(Box.createRigidArea(new Dimension(0, 14)));
        sumCard.add(totalPointsLbl);
        sumCard.add(Box.createRigidArea(new Dimension(0, 6)));
        sumCard.add(formulaLbl);
        sumCard.add(Box.createRigidArea(new Dimension(0, 12)));
        sumCard.add(scaleInfo);

        grid.add(sumCard, gbc);
        add(grid, BorderLayout.CENTER);
        refreshData();
    }

    private JLabel makeLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("SansSerif", Font.BOLD, 13));
        l.setForeground(LaporAdminApp.TEXT_PRIMARY);
        l.setAlignmentX(Component.LEFT_ALIGNMENT);
        return l;
    }

    private void updateLiveSummary() {
        int d = damageCombo.getSelectedIndex() + 1;
        int u = impactCombo.getSelectedIndex() + 1;
        int g = urgencyCombo.getSelectedIndex() + 1;
        int total = d + u + g;
        int score = (int) Math.round((total / 15.0) * 100.0);
        String label = score >= 80 ? "Tinggi" : (score >= 50 ? "Sedang" : "Rendah");

        bigScoreLbl.setText(String.valueOf(score));
        prioBadge.setStatusText(label);
        totalPointsLbl.setText("Total nilai: " + total + " dari 15");
        formulaLbl.setText("<html>Skor = (" + total + "/15) × 100, dibulatkan menjadi <b>" + score + "</b>.</html>");
    }

    public void refreshData() {
        syncing = true;
        reportCombo.removeAllItems();
        ReportModel.DamageReport r = model.findById(mainFrame.getSelectedReportId());
        for (ReportModel.DamageReport item : model.reports) {
            String label = item.id + "  " + item.title;
            reportCombo.addItem(label);
            if (r != null && item.id.equals(r.id)) {
                reportCombo.setSelectedItem(label);
            }
        }
        if (r != null) {
            selectedMetaLbl.setText("Kategori: " + r.category + "  •  Lokasi: " + r.location);
            damageCombo.setSelectedIndex(Math.max(0, Math.min(4, r.damageLevel - 1)));
            impactCombo.setSelectedIndex(Math.max(0, Math.min(4, r.userImpact - 1)));
            urgencyCombo.setSelectedIndex(Math.max(0, Math.min(4, r.urgencyLevel - 1)));
            noteArea.setText(r.assessmentNote);
        }
        syncing = false;
        updateLiveSummary();
    }
}