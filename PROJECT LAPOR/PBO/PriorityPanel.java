import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class PriorityPanel extends JPanel {
    private final ReportModel model;
    private final MainFrame mainFrame;

    private final JComboBox<String> filterCombo = new JComboBox<>(new String[]{"Semua Prioritas", "Tinggi", "Sedang", "Rendah"});
    private final JComboBox<String> sortCombo = new JComboBox<>(new String[]{"Urutkan: Skor Tertinggi", "Urutkan: Skor Terendah"});
    private final JPanel rowsContainer = new JPanel();

    public PriorityPanel(ReportModel model, MainFrame mainFrame) {
        this.model = model;
        this.mainFrame = mainFrame;

        setLayout(new BorderLayout(0, 18));
        setBackground(LaporAdminApp.BG_APP);
        setBorder(new EmptyBorder(24, 28, 28, 28));

        JPanel northWrap = new JPanel();
        northWrap.setLayout(new BoxLayout(northWrap, BoxLayout.Y_AXIS));
        northWrap.setOpaque(false);

        JPanel headerRow = new JPanel(new BorderLayout());
        headerRow.setOpaque(false);
        headerRow.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel titles = new JPanel();
        titles.setLayout(new BoxLayout(titles, BoxLayout.Y_AXIS));
        titles.setOpaque(false);

        JLabel title = new JLabel("Prioritas Laporan");
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        JLabel sub = new JLabel("Skor dan kategori prioritas penanganan laporan");
        sub.setForeground(LaporAdminApp.TEXT_MUTED);
        titles.add(title);
        titles.add(Box.createRigidArea(new Dimension(0, 3)));
        titles.add(sub);

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        controls.setOpaque(false);
        filterCombo.addActionListener(e -> refreshData());
        sortCombo.addActionListener(e -> refreshData());
        controls.add(filterCombo);
        controls.add(sortCombo);

        headerRow.add(titles, BorderLayout.WEST);
        headerRow.add(controls, BorderLayout.EAST);
        northWrap.add(headerRow);
        northWrap.add(Box.createRigidArea(new Dimension(0, 16)));

        JPanel summaryGrid = new JPanel(new GridLayout(1, 3, 16, 0));
        summaryGrid.setOpaque(false);
        summaryGrid.setAlignmentX(Component.LEFT_ALIGNMENT);
        summaryGrid.add(buildPrioCard("Prioritas Tinggi", String.valueOf(model.highPrioritySummary), "Tinggi: 80–100"));
        summaryGrid.add(buildPrioCard("Prioritas Sedang", String.valueOf(model.mediumPrioritySummary), "Sedang: 50–79"));
        summaryGrid.add(buildPrioCard("Prioritas Rendah", String.valueOf(model.lowPrioritySummary), "Rendah: 0–49"));

        northWrap.add(summaryGrid);
        add(northWrap, BorderLayout.NORTH);

        UIUtils.RoundedPanel tableCard = new UIUtils.RoundedPanel(14, LaporAdminApp.BG_WHITE, LaporAdminApp.BORDER_COLOR);
        tableCard.setLayout(new BorderLayout());
        tableCard.setBorder(new EmptyBorder(16, 20, 16, 20));

        JPanel tableHead = new JPanel(new GridLayout(1, 5, 10, 0));
        tableHead.setOpaque(false);
        tableHead.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, LaporAdminApp.BORDER_COLOR),
                new EmptyBorder(0, 6, 10, 6)
        ));
        for (String h : new String[]{"Judul", "Skor", "Prioritas", "Status", "Aksi"}) {
            JLabel hl = new JLabel(h);
            hl.setFont(new Font("SansSerif", Font.BOLD, 12));
            hl.setForeground(LaporAdminApp.TEXT_MUTED);
            tableHead.add(hl);
        }
        tableCard.add(tableHead, BorderLayout.NORTH);

        rowsContainer.setLayout(new BoxLayout(rowsContainer, BoxLayout.Y_AXIS));
        rowsContainer.setOpaque(false);
        tableCard.add(rowsContainer, BorderLayout.CENTER);

        add(tableCard, BorderLayout.CENTER);
        refreshData();
    }

    private JPanel buildPrioCard(String label, String value, String range) {
        UIUtils.RoundedPanel card = new UIUtils.RoundedPanel(14, LaporAdminApp.BG_WHITE, LaporAdminApp.BORDER_COLOR);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(16, 18, 16, 18));

        JLabel l = new JLabel(label);
        l.setForeground(LaporAdminApp.TEXT_MUTED);
        JLabel v = new JLabel(value);
        v.setFont(new Font("SansSerif", Font.BOLD, 26));
        JLabel r = new JLabel(range);
        r.setFont(new Font("SansSerif", Font.PLAIN, 11));
        r.setForeground(LaporAdminApp.TEXT_MUTED);

        card.add(l);
        card.add(Box.createRigidArea(new Dimension(0, 4)));
        card.add(v);
        card.add(Box.createRigidArea(new Dimension(0, 4)));
        card.add(r);
        return card;
    }

    public void refreshData() {
        List<ReportModel.DamageReport> list = new ArrayList<>(model.reports);
        String filter = filterCombo.getSelectedItem().toString();
        boolean highestFirst = sortCombo.getSelectedIndex() == 0;

        list.sort(highestFirst
                ? Comparator.comparingInt((ReportModel.DamageReport r) -> r.priorityScore).reversed()
                : Comparator.comparingInt(r -> r.priorityScore));

        rowsContainer.removeAll();
        for (ReportModel.DamageReport r : list) {
            if (!"Semua Prioritas".equals(filter) && !r.getPriorityLabel().equalsIgnoreCase(filter)) {
                continue;
            }
            rowsContainer.add(buildRow(r));
        }
        rowsContainer.revalidate();
        rowsContainer.repaint();
    }

    private JPanel buildRow(ReportModel.DamageReport r) {
        JPanel row = new JPanel(new GridLayout(1, 5, 10, 0));
        row.setOpaque(false);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 52));
        row.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, LaporAdminApp.BORDER_COLOR),
                new EmptyBorder(10, 6, 10, 6)
        ));

        JLabel t = new JLabel(r.title);
        t.setFont(new Font("SansSerif", Font.BOLD, 13));

        JLabel s = new JLabel(String.valueOf(r.priorityScore));
        s.setFont(new Font("SansSerif", Font.BOLD, 13));

        JPanel prioWrap = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 2));
        prioWrap.setOpaque(false);
        prioWrap.add(new UIUtils.PillBadge(r.getPriorityLabel()));

        JPanel stWrap = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 2));
        stWrap.setOpaque(false);
        stWrap.add(new UIUtils.PillBadge(r.status));

        JPanel actWrap = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        actWrap.setOpaque(false);
        JButton btn = UIUtils.createOutlineButton("Lihat");
        btn.addActionListener(e -> mainFrame.openDetail(r.id));
        actWrap.add(btn);

        row.add(t);
        row.add(s);
        row.add(prioWrap);
        row.add(stWrap);
        row.add(actWrap);
        return row;
    }
}