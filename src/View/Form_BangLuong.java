package View;

import Controller.BangLuongController;
import Controller.ChamCongController;
import Main.main_qlnv;
import Model.BangLuong;
import Model.ChamCong;
import Model.NhanVien;
import Model.TableCellRenderer;
import Model_DAO.ChamCongDao;
import Model_DAO.NhanVienDao;
import com.formdev.flatlaf.FlatClientProperties;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Frame;
import java.io.File;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import raven.popup.DefaultOption;
import raven.popup.GlassPanePopup;
import raven.popup.component.SimplePopupBorder;

public class Form_BangLuong extends javax.swing.JPanel {

    private List<BangLuong> listBangLuong = new ArrayList<>();

    public List<BangLuong> getListBangLuong() {
        return listBangLuong;
    }

    public void setListBangLuong(List<BangLuong> listBangLuong) {
        this.listBangLuong = listBangLuong;
    }

    public Form_BangLuong() {
        initComponents();

        init();

        scroll.setBorder(BorderFactory.createEmptyBorder());
        tbTinhLuong.setFocusable(false);
        tbTinhLuong.putClientProperty("JTable.showVerticalLines", true);
        tbTinhLuong.putClientProperty("JTable.showHorizontalLines", true);
        tbTinhLuong.setGridColor(new Color(220, 220, 220));
        tbTinhLuong.setFont(new Font("Roboto", Font.PLAIN, 14));
        tbTinhLuong.getTableHeader().setFont(new Font("Roboto", Font.BOLD, 12));
    }

    private void init() {
        panel.putClientProperty(FlatClientProperties.STYLE,
                "arc:25;"
                + "background:$Table.background");
        tbTinhLuong.getTableHeader().putClientProperty(FlatClientProperties.STYLE,
                "height:30;"
                + "hoverBackground:null;"
                + "pressedBackground:null;"
                + "separatorColor:$TableHeader.background;"
                + "font:bold;");
        tbTinhLuong.putClientProperty(FlatClientProperties.STYLE,
                "rowHeight:30;"
                + "showHorizontalLines:true;"
                + "intercellSpacing:0,1;"
                + "cellFocusColor:$TableHeader.hoverBackground;"
                + "selectionBackground:$TableHeader.hoverBackground;"
                + "selectionForeground:$Table.foreground;");
        scroll.getVerticalScrollBar().putClientProperty(FlatClientProperties.STYLE,
                "trackArc:999;"
                + "trackInsets:3,3,3,3;"
                + "thumbInsets:3,3,3,3;"
                + "background:$Table.background;");
        tbChamCong.getTableHeader().putClientProperty(FlatClientProperties.STYLE,
                "height:30;"
                + "hoverBackground:null;"
                + "pressedBackground:null;"
                + "separatorColor:$TableHeader.background;"
                + "font:bold;");
        tbChamCong.putClientProperty(FlatClientProperties.STYLE,
                "rowHeight:30;"
                + "showHorizontalLines:true;"
                + "intercellSpacing:0,1;"
                + "cellFocusColor:$TableHeader.hoverBackground;"
                + "selectionBackground:$TableHeader.hoverBackground;"
                + "selectionForeground:$Table.foreground;");
        scroll1.getVerticalScrollBar().putClientProperty(FlatClientProperties.STYLE,
                "trackArc:999;"
                + "trackInsets:3,3,3,3;"
                + "thumbInsets:3,3,3,3;"
                + "background:$Table.background;");

        loadTable();
        loadComboboxNhanVien();
    }

    public void loadTable() {
        //căn giữa
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

        for (int i = 0; i < tbChamCong.getColumnCount(); i++) {
            tbChamCong.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
        //đổ dữ liệu vào table chấm công
        DefaultTableModel model = (DefaultTableModel) tbChamCong.getModel();
        model.setRowCount(0);
        tbChamCong.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        List<ChamCong> listcc = ChamCongDao.ListChamCong();
        List<NhanVien> listnv = NhanVienDao.ListNhanVien();
        for (NhanVien nv : listnv) {
            for (ChamCong cc : listcc) {
                if (nv.getMaNV().equals(cc.getMaNhanVien())) {
                    model.addRow(new Object[]{
                        cc.getMaNhanVien(),
                        nv.getHoTen(),
                        cc.getDate().toString(),
                        cc.getTrangThai(),}
                    );
                }
            }
        }
        tbChamCong.getColumnModel().getColumn(3).setCellRenderer(new TableCellRenderer());
    }

    public void loadComboboxNhanVien() {
        List<NhanVien> listNV = NhanVienDao.ListNhanVien();
        cbxNV.addItem("Tất cả");
        for (NhanVien items : listNV) {
            cbxNV.addItem(items.getHoTen());
        }
    }

    public List<ChamCong> FilterTable() {
        int thang = chThang.getMonth() + 1;
        int nam = chNam.getYear();
        String tenNV = cbxNV.getSelectedItem().toString();
        List<ChamCong> listCC = ChamCongController.locChamCong(thang, nam, tenNV);
        List<NhanVien> listnv = NhanVienDao.ListNhanVien();
        DefaultTableModel model = (DefaultTableModel) tbChamCong.getModel();
        model.setRowCount(0);
        tbChamCong.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        for (NhanVien nv : listnv) {
            for (ChamCong cc : listCC) {
                if (nv.getMaNV().equals(cc.getMaNhanVien())) {
                    model.addRow(new Object[]{
                        cc.getMaNhanVien(),
                        nv.getHoTen(),
                        cc.getDate().toString(),
                        cc.getTrangThai(),}
                    );
                }
            }
        }
        return listCC;
    }

    public List<BangLuong> loadTableTinhLuong() {
        //căn giữa
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

        for (int i = 0; i < tbTinhLuong.getColumnCount(); i++) {
            tbTinhLuong.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
        //đổ dữ liệu vào table chấm công
        DefaultTableModel model = (DefaultTableModel) tbTinhLuong.getModel();
        model.setRowCount(0);
        tbTinhLuong.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        //định dạng số
        DecimalFormat df = new DecimalFormat("#,###");
        List<ChamCong> listcc = FilterTable();
        int thang = chThang.getMonth() + 1;
        List<BangLuong> listBL = BangLuongController.ListBangLuong(listcc, thang);
        for (BangLuong bl : listBL) {
            model.addRow(new Object[]{
                bl.getNhanVien().getHoTen(),
                thang,
                bl.getSoNgayCong(),
                df.format(bl.getNhanVien().getLuongCoBan()),
                bl.getSoNgayDiTre(),
                df.format(bl.getTongLuong()),}
            );
        }
        return listBL;

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel = new javax.swing.JPanel();
        scroll = new javax.swing.JScrollPane();
        tbTinhLuong = new javax.swing.JTable();
        scroll1 = new javax.swing.JScrollPane();
        tbChamCong = new javax.swing.JTable();
        jSeparator1 = new javax.swing.JSeparator();
        btnTinhLuong = new Model.ButtonAction();
        btnXuatFile = new Model.ButtonAction();
        btnThongKe = new Model.ButtonAction();
        cbxNV = new javax.swing.JComboBox<>();
        chThang = new com.toedter.calendar.JMonthChooser();
        chNam = new com.toedter.calendar.JYearChooser();

        setOpaque(false);

        panel.setBackground(new java.awt.Color(243, 243, 243));

        scroll.setBackground(new java.awt.Color(255, 255, 255));
        scroll.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));

        tbTinhLuong.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Tên nhân viên", "Tháng", "Số ngày công", "Lương", "Số ngày đi trễ", "Tổng lương tạm tính"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tbTinhLuong.getTableHeader().setReorderingAllowed(false);
        scroll.setViewportView(tbTinhLuong);

        scroll1.setBackground(new java.awt.Color(255, 255, 255));
        scroll1.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));

        tbChamCong.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã nhân viên", "Tên nhân viên", "Ngày", "Trạng thái"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.Object.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, true, true
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tbChamCong.getTableHeader().setReorderingAllowed(false);
        scroll1.setViewportView(tbChamCong);

        jSeparator1.setForeground(new java.awt.Color(0, 65, 106));
        jSeparator1.setOpaque(true);

        javax.swing.GroupLayout panelLayout = new javax.swing.GroupLayout(panel);
        panel.setLayout(panelLayout);
        panelLayout.setHorizontalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jSeparator1)
                    .addComponent(scroll, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 826, Short.MAX_VALUE)
                    .addComponent(scroll1, javax.swing.GroupLayout.Alignment.LEADING))
                .addContainerGap())
        );
        panelLayout.setVerticalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(scroll1, javax.swing.GroupLayout.PREFERRED_SIZE, 269, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 3, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(scroll, javax.swing.GroupLayout.DEFAULT_SIZE, 268, Short.MAX_VALUE)
                .addContainerGap())
        );

        btnTinhLuong.setText("Tính lương");
        btnTinhLuong.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnTinhLuong.setPreferredSize(new java.awt.Dimension(100, 35));
        btnTinhLuong.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTinhLuongActionPerformed(evt);
            }
        });

        btnXuatFile.setText("Xuất File");
        btnXuatFile.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnXuatFile.setPreferredSize(new java.awt.Dimension(100, 35));
        btnXuatFile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXuatFileActionPerformed(evt);
            }
        });

        btnThongKe.setText("Thống kê");
        btnThongKe.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnThongKe.setPreferredSize(new java.awt.Dimension(100, 35));
        btnThongKe.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThongKeActionPerformed(evt);
            }
        });

        cbxNV.setPreferredSize(new java.awt.Dimension(80, 30));
        cbxNV.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbxNVActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(cbxNV, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(chThang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(chNam, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnTinhLuong, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(panel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnXuatFile, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnThongKe, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(btnTinhLuong, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(cbxNV, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(chThang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(chNam, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addComponent(panel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnXuatFile, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnThongKe, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void cbxNVActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbxNVActionPerformed
        // TODO add your handling code here:
        FilterTable();
    }//GEN-LAST:event_cbxNVActionPerformed

    private void btnTinhLuongActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTinhLuongActionPerformed
        // TODO add your handling code here:
        loadTableTinhLuong();
    }//GEN-LAST:event_btnTinhLuongActionPerformed

    private void btnThongKeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThongKeActionPerformed
        // TODO add your handling code here:
        Form_BangLuong fbl = new Form_BangLuong();
        fbl.setListBangLuong(loadTableTinhLuong());

        BieuDo bieuDoPanel = new BieuDo(fbl); // BieuDo extends JPanel

// Tạo panel bao toàn bộ, ép size thực sự
        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setPreferredSize(new Dimension(900, 550));
        contentPanel.setSize(900, 600);
        contentPanel.add(bieuDoPanel, BorderLayout.CENTER);

// Đảm bảo BieuDo không bị co lại
        bieuDoPanel.setPreferredSize(new Dimension(900, 550));
        bieuDoPanel.setMinimumSize(new Dimension(900, 550));
        bieuDoPanel.setSize(900, 550);

        DefaultOption option = new DefaultOption() {
            @Override
            public boolean closeWhenClickOutside() {
                return true;
            }
        };

        SimplePopupBorder popup = new SimplePopupBorder(contentPanel, "Biểu đồ", new String[]{"Đóng"}, (pc, i) -> {
            pc.closePopup();
        });
        popup.setPreferredSize(new Dimension(900, 550));
        popup.setSize(900, 550);

        GlassPanePopup.showPopup(popup, option);
    }//GEN-LAST:event_btnThongKeActionPerformed

    private void btnXuatFileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXuatFileActionPerformed
        // TODO add your handling code here:
        int thang = chThang.getMonth() + 1;

        // Tạo hộp thoại chọn vị trí lưu
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Chọn vị trí lưu bảng lương");

        // Chỉ cho phép lưu file .xlsx
        FileNameExtensionFilter filter = new FileNameExtensionFilter("Excel Files (*.xlsx)", "xlsx");
        fileChooser.setFileFilter(filter);

        // Gợi ý tên file mặc định
        fileChooser.setSelectedFile(new File("BangLuongThang" + thang + ".xlsx"));

        // Hiển thị hộp thoại
        int userSelection = fileChooser.showSaveDialog(null);

        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File fileToSave = fileChooser.getSelectedFile();

            // Đảm bảo tên file có đuôi .xlsx
            String filePath = fileToSave.getAbsolutePath();
            if (!filePath.toLowerCase().endsWith(".xlsx")) {
                filePath += ".xlsx";
            }

            // Gọi hàm xuất Excel
            BangLuongController.exportToExcel(tbTinhLuong, filePath);
        }
    }//GEN-LAST:event_btnXuatFileActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private Model.ButtonAction btnThongKe;
    private Model.ButtonAction btnTinhLuong;
    private Model.ButtonAction btnXuatFile;
    private javax.swing.JComboBox<String> cbxNV;
    private com.toedter.calendar.JYearChooser chNam;
    private com.toedter.calendar.JMonthChooser chThang;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JPanel panel;
    private javax.swing.JScrollPane scroll;
    private javax.swing.JScrollPane scroll1;
    private javax.swing.JTable tbChamCong;
    private javax.swing.JTable tbTinhLuong;
    // End of variables declaration//GEN-END:variables
}
