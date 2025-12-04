package View;

import Model.BangLuong;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import org.knowm.xchart.CategoryChart;
import org.knowm.xchart.CategoryChartBuilder;
import org.knowm.xchart.XChartPanel;

public class BieuDo extends javax.swing.JPanel {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(BieuDo.class.getName());
    private Form_BangLuong fbl;
    private JPanel chartContainer = new JPanel(new BorderLayout());
    private JComboBox<String> cbxLoai;

    public BieuDo(Form_BangLuong fbl) {
        this.fbl = fbl;
        init();
    }

    private void init() {
        Color backgroundColor = new Color(246, 246, 246);  // Màu nền chính

        setLayout(new BorderLayout());
        setBackground(backgroundColor);  // Nền toàn panel

        // ComboBox chọn loại biểu đồ
        cbxLoai = new JComboBox<>(new String[]{"Lương", "Số ngày công", "Số ngày đi trễ"});
        cbxLoai.setSelectedIndex(0);
        cbxLoai.setBackground(Color.WHITE);       // Màu nền combo
        cbxLoai.setFocusable(false);

        // Panel chứa ComboBox
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        topPanel.setBackground(backgroundColor);
        topPanel.add(new JLabel("Chọn loại:"));
        topPanel.add(cbxLoai);

        // Biểu đồ ban đầu
        List<BangLuong> listBL = this.fbl.getListBangLuong();
        VeBieuDo(listBL, cbxLoai.getSelectedItem().toString());

        cbxLoai.addActionListener(e -> {
            VeBieuDo(listBL, cbxLoai.getSelectedItem().toString());
        });

        // Chart container
        chartContainer.setBackground(backgroundColor);

        add(topPanel, BorderLayout.NORTH);
        add(chartContainer, BorderLayout.CENTER);
    }

    public void VeBieuDo(List<BangLuong> listBL, String luaChon) {
        chartContainer.removeAll();

        List<String> tenNV = new ArrayList<>();
        List<Number> data = new ArrayList<>();

        for (BangLuong bl : listBL) {
            tenNV.add(bl.getNhanVien().getHoTen());
            switch (luaChon) {
                case "Lương" ->
                    data.add(bl.getTongLuong());
                case "Số ngày công" ->
                    data.add(bl.getSoNgayCong());
                case "Số ngày đi trễ" ->
                    data.add(bl.getSoNgayDiTre());
            }
        }

        if (tenNV.isEmpty() || data.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Không có dữ liệu để hiển thị!");
            return;
        }

        CategoryChart chart = new CategoryChartBuilder()
                .width(tenNV.size() * 50) // 50 pixels mỗi cột
                .height(450)
                .title(luaChon)
                .xAxisTitle("Nhân viên")
                .yAxisTitle(luaChon.equals("Lương") ? "VNĐ" : "Ngày")
                .build();

        chart.addSeries(luaChon, tenNV, data);
        chart.getStyler().setYAxisDecimalPattern("#,###,###");
        chart.getStyler().setLegendVisible(false);
        chart.getStyler().setXAxisLabelRotation(35);

        // Màu nền đẹp
        Color lightGray = new Color(246, 246, 246);
        chart.getStyler().setChartBackgroundColor(lightGray);
        chart.getStyler().setPlotBackgroundColor(lightGray);
        chart.getStyler().setPlotBorderVisible(false);
        chart.getStyler().setChartTitleBoxVisible(false);
        chart.getStyler().setLegendBackgroundColor(lightGray);

        // Panel chứa biểu đồ
        XChartPanel<CategoryChart> chartPanel = new XChartPanel<>(chart);
        chartPanel.setPreferredSize(new Dimension(tenNV.size() * 50, 450)); // Giãn theo số NV

        // ScrollPane chỉ cuộn ngang, không dọc
        JScrollPane scrollPane = new JScrollPane(chartPanel,
                JScrollPane.VERTICAL_SCROLLBAR_NEVER,
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);

        chartContainer.add(scrollPane, BorderLayout.CENTER);
        chartContainer.revalidate();
        chartContainer.repaint();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setOpaque(false);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 900, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 550, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
