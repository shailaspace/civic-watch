import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class StatisticsPanel extends JPanel {
    private final ReportModel model;

    public StatisticsPanel(ReportModel model, MainFrame mainFrame) {
        this.model = model;

        setLayout(new BorderLayout(0, 18));
        setBackground(LaporAdminApp.BG_APP);
        setBorder(new EmptyBorder(24, 28, 28, 28));

        JPanel northWrap = new JPanel();
        northWrap.setLayout(new BoxLayout(northWrap, BoxLayout.Y_AXIS));
        northWrap.setOpaque(false);

        JPanel topRow = new JPanel(new BorderLayout());
        topRow.setOpaque(false);
        topRow.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel titles = new JPanel();
        titles.setLayout(new BoxLayout(titles, BoxLayout.Y_AXIS));
        titles.setOpaque(false);

        JLabel title = new JLabel("Statistik Laporan");
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        JLabel sub = new JLabel("Ringkasan statistik dan perkembangan laporan");
        sub.setForeground(LaporAdminApp.TEXT_MUTED);
        titles.add(title);
        titles.add(Box.createRigidArea(new Dimension(0, 3)));
        titles.add(sub);

        JPanel rightMeta = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 4));
        rightMeta.setOpaque(false);
        JLabel dataUntil = new JLabel("Data hingga 27 Nov 2026");
        dataUntil.setFont(new Font("SansSerif", Font.PLAIN, 12));
        dataUntil.setForeground(LaporAdminApp.TEXT_MUTED);
        JComboBox<String> yearBox = new JComboBox<>(new String[]{"Tahun 2026"});
        rightMeta.add(dataUntil);
        rightMeta.add(yearBox);

        topRow.add(titles, BorderLayout.WEST);
        topRow.add(rightMeta, BorderLayout.EAST);
        northWrap.add(topRow);
        northWrap.add(Box.createRigidArea(new Dimension(0, 16)));

        JPanel kpiGrid = new JPanel(new GridLayout(1, 3, 16, 0));
        kpiGrid.setOpaque(false);
        kpiGrid.setAlignmentX(Component.LEFT_ALIGNMENT);
        kpiGrid.add(buildKpi("Laporan", String.valueOf(model.totalReportsCount)));
        kpiGrid.add(buildKpi("Selesai", String.valueOf(model.completedCount)));
        kpiGrid.add(buildKpi("Diproses", String.valueOf(model.inProgressCount)));

        northWrap.add(kpiGrid);
        add(northWrap, BorderLayout.NORTH);

        JPanel centerCol = new JPanel();
        centerCol.setLayout(new BoxLayout(centerCol, BoxLayout.Y_AXIS));
        centerCol.setOpaque(false);

        MonthlyChartCard monthlyChart = new MonthlyChartCard(model.months, model.monthlyCounts);
        monthlyChart.setPreferredSize(new Dimension(0, 270));
        monthlyChart.setAlignmentX(Component.LEFT_ALIGNMENT);
        centerCol.add(monthlyChart);
        centerCol.add(Box.createRigidArea(new Dimension(0, 16)));

        JPanel bottomGrid = new JPanel(new GridLayout(1, 2, 16, 0));
        bottomGrid.setOpaque(false);
        bottomGrid.setAlignmentX(Component.LEFT_ALIGNMENT);

        bottomGrid.add(buildHorizontalBreakdown(
                "Status Laporan",
                new String[]{"Selesai", "Diproses", "Menunggu"},
                new int[]{model.completedCount, model.inProgressCount, model.waitingCount},
                new Color[]{new Color(22, 163, 74), new Color(37, 99, 235), new Color(217, 119, 6)},
                model.totalReportsCount
        ));

        bottomGrid.add(buildHorizontalBreakdown(
                "Laporan per Kategori",
                model.categories,
                model.categoryCounts,
                new Color[]{
                        LaporAdminApp.BRAND_PINK,
                        LaporAdminApp.BRAND_PINK,
                        LaporAdminApp.BRAND_PINK,
                        LaporAdminApp.BRAND_PINK
                },
                6
        ));

        centerCol.add(bottomGrid);
        add(centerCol, BorderLayout.CENTER);
    }

    private JPanel buildKpi(String label, String val) {
        UIUtils.RoundedPanel card = new UIUtils.RoundedPanel(14, LaporAdminApp.BG_WHITE, LaporAdminApp.BORDER_COLOR);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(16, 20, 16, 20));
        JLabel l = new JLabel(label);
        l.setForeground(LaporAdminApp.TEXT_MUTED);
        JLabel v = new JLabel(val);
        v.setFont(new Font("SansSerif", Font.BOLD, 28));
        card.add(l);
        card.add(Box.createRigidArea(new Dimension(0, 4)));
        card.add(v);
        return card;
    }

    private JPanel buildHorizontalBreakdown(String title, String[] labels, int[] values, Color[] colors, int maxVal) {
        UIUtils.RoundedPanel card = new UIUtils.RoundedPanel(14, LaporAdminApp.BG_WHITE, LaporAdminApp.BORDER_COLOR);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(18, 20, 18, 20));

        JLabel h = new JLabel(title);
        h.setFont(new Font("SansSerif", Font.BOLD, 15));
        h.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(h);
        card.add(Box.createRigidArea(new Dimension(0, 14)));

        for (int i = 0; i < labels.length; i++) {
            final int count = values[i];
            final Color barColor = colors[i];

            JPanel item = new JPanel(new BorderLayout(0, 5));
            item.setOpaque(false);
            item.setAlignmentX(Component.LEFT_ALIGNMENT);

            JPanel topText = new JPanel(new BorderLayout());
            topText.setOpaque(false);
            JLabel nameLbl = new JLabel(labels[i]);
            nameLbl.setFont(new Font("SansSerif", Font.PLAIN, 13));
            JLabel numLbl = new JLabel(String.valueOf(count));
            numLbl.setFont(new Font("SansSerif", Font.BOLD, 13));
            topText.add(nameLbl, BorderLayout.WEST);
            topText.add(numLbl, BorderLayout.EAST);

            JPanel barTrack = new JPanel() {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(LaporAdminApp.BG_SUBTLE);
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);

                    int fillW = (int) Math.round((count / (double) Math.max(1, maxVal)) * getWidth());
                    g2.setColor(barColor);
                    g2.fillRoundRect(0, 0, Math.max(8, fillW), getHeight(), 8, 8);
                    g2.dispose();
                }
            };
            barTrack.setPreferredSize(new Dimension(0, 10));
            barTrack.setOpaque(false);

            item.add(topText, BorderLayout.NORTH);
            item.add(barTrack, BorderLayout.SOUTH);

            card.add(item);
            if (i < labels.length - 1) {
                card.add(Box.createRigidArea(new Dimension(0, 12)));
            }
        }
        return card;
    }

    public void refreshData() {
        repaint();
    }

    private static class MonthlyChartCard extends UIUtils.RoundedPanel {
        private final String[] months;
        private final int[] counts;

        MonthlyChartCard(String[] months, int[] counts) {
            super(14, LaporAdminApp.BG_WHITE, LaporAdminApp.BORDER_COLOR);
            this.months = months;
            this.counts = counts;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            g2.setFont(new Font("SansSerif", Font.BOLD, 15));
            g2.setColor(LaporAdminApp.TEXT_PRIMARY);
            g2.drawString("Laporan per Bulan", 22, 30);

            g2.setFont(new Font("SansSerif", Font.PLAIN, 12));
            g2.setColor(LaporAdminApp.TEXT_MUTED);
            g2.drawString("Jumlah laporan masuk Januari–November 2026", 22, 48);

            int left = 42;
            int right = 24;
            int top = 72;
            int bottom = 40;
            int w = Math.max(120, getWidth() - left - right);
            int h = Math.max(80, getHeight() - top - bottom);
            int maxY = 4;

            g2.setFont(new Font("SansSerif", Font.PLAIN, 11));
            for (int tick = 0; tick <= maxY; tick++) {
                int y = top + h - (int) Math.round((tick / (double) maxY) * h);
                g2.setColor(new Color(241, 245, 249));
                g2.drawLine(left, y, left + w, y);
                g2.setColor(LaporAdminApp.TEXT_MUTED);
                g2.drawString(String.valueOf(tick), left - 18, y + 4);
            }

            int slotW = w / months.length;
            int barW = Math.min(34, Math.max(16, slotW - 24));

            for (int i = 0; i < months.length; i++) {
                int val = counts[i];
                int cx = left + i * slotW + slotW / 2;
                int x = cx - barW / 2;
                int barH = (int) Math.round((val / (double) maxY) * h);
                int y = top + h - barH;

                if (val > 0) {
                    g2.setColor(LaporAdminApp.BRAND_PINK);
                    g2.fillRoundRect(x, y, barW, barH, 8, 8);
                }

                g2.setColor(LaporAdminApp.TEXT_SECONDARY);
                String valText = String.valueOf(val);
                int valY = val > 0 ? y - 6 : (top + h - 6);
                g2.drawString(valText, cx - g2.getFontMetrics().stringWidth(valText) / 2, valY);

                g2.setColor(LaporAdminApp.TEXT_MUTED);
                g2.drawString(months[i], cx - g2.getFontMetrics().stringWidth(months[i]) / 2, top + h + 20);
            }

            g2.dispose();
        }
    }
}