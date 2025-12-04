package View;

import Main.main_qlnv;
import Model.ChamCong;
import Model.NhanVien;
import Model.TableCellRenderer;
import Model.TaiKhoan;
import Model_DAO.ChamCongDao;
import Model_DAO.NhanVienDao;
import com.formdev.flatlaf.FlatClientProperties;
import java.awt.Color;
import java.awt.Font;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import raven.toast.Notifications;

public class Form_TrangChu extends javax.swing.JPanel {

    public Form_TrangChu(TaiKhoan tk) {
        this.taikhoan = tk;
        initComponents();
        init();

        tbChamCong.putClientProperty("JTable.showVerticalLines", true);
        tbChamCong.putClientProperty("JTable.showHorizontalLines", true);
        tbChamCong.setGridColor(new Color(220, 220, 220));
        tbChamCong.setFont(new Font("Roboto", Font.PLAIN, 14));
        tbChamCong.getTableHeader().setFont(new Font("Roboto", Font.BOLD, 12));
    }

    private TaiKhoan taikhoan;

    public TaiKhoan getTaikhoan() {
        return taikhoan;
    }

    public void setTaikhoan(TaiKhoan tk) {
        this.taikhoan = tk;
    }

    private void init() {
        panel.putClientProperty(FlatClientProperties.STYLE,
                "arc:25;"
                + "background:$Table.background");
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
        scroll.getVerticalScrollBar().putClientProperty(FlatClientProperties.STYLE,
                "trackArc:999;"
                + "trackInsets:3,3,3,3;"
                + "thumbInsets:3,3,3,3;"
                + "background:$Table.background;");

        loadTable();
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
        String tenNV = "";
        for (NhanVien nv : listnv) {
            if (nv.getMaNV().equals(taikhoan.getMaNhanVien())) {
                tenNV = nv.getHoTen();
                break;
            }
        }

        // Đổ dữ liệu chấm công của mã nhân viên này
        for (ChamCong cc : listcc) {
            if (cc.getMaNhanVien().equals(taikhoan.getMaNhanVien())) {
                model.addRow(new Object[]{
                    cc.getMaNhanVien(),
                    tenNV,
                    cc.getDate().toString(), // hoặc định dạng lại nếu muốn
                    cc.getTrangThai()
                });
            }
        }
        // đổi trạng thái thì hình tròn
        tbChamCong.getColumnModel().getColumn(3).setCellRenderer(new TableCellRenderer());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel = new javax.swing.JPanel();
        scroll = new javax.swing.JScrollPane();
        tbChamCong = new javax.swing.JTable();
        btnDiemDanh = new Model.ButtonAction();
        jLabel1 = new javax.swing.JLabel();

        setOpaque(false);

        panel.setBackground(new java.awt.Color(235, 235, 235));
        panel.setPreferredSize(new java.awt.Dimension(838, 619));

        scroll.setBackground(new java.awt.Color(234, 234, 234));
        scroll.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));

        tbChamCong.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã NV", "Họ tên", "Ngày", "Trạng thái"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tbChamCong.setOpaque(false);
        tbChamCong.getTableHeader().setReorderingAllowed(false);
        scroll.setViewportView(tbChamCong);

        javax.swing.GroupLayout panelLayout = new javax.swing.GroupLayout(panel);
        panel.setLayout(panelLayout);
        panelLayout.setHorizontalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(scroll, javax.swing.GroupLayout.DEFAULT_SIZE, 826, Short.MAX_VALUE)
                .addContainerGap())
        );
        panelLayout.setVerticalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(scroll, javax.swing.GroupLayout.PREFERRED_SIZE, 605, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        btnDiemDanh.setText("Điểm danh");
        btnDiemDanh.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnDiemDanh.setPreferredSize(new java.awt.Dimension(100, 30));
        btnDiemDanh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDiemDanhActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("Chấm công và lịch sử chấm công");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(panel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnDiemDanh, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnDiemDanh, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panel, javax.swing.GroupLayout.DEFAULT_SIZE, 617, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnDiemDanhActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDiemDanhActionPerformed
        // TODO add your handling code here:
        String maNV = taikhoan.getMaNhanVien();
        //Lấy ngày giờ hiện tại 
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter df = DateTimeFormatter.ofPattern("yyyy/MM/dd");
        String nowFormat = now.format(df);
        int trangThai;
        int gio = now.getHour();
        System.out.println(String.valueOf(gio));
        if (gio < 7) {
            trangThai = 1;
        } else {
            trangThai = 0;
        }
        Date ngayHienTai = Date.from(now.atZone(ZoneId.systemDefault()).toInstant());
        ChamCong cc = new ChamCong(maNV, ngayHienTai, trangThai);
        System.out.println(cc.getDate().getTime());
        int themChamCong = ChamCongDao.ThemChamCong(cc);
        if (themChamCong == 0) {
            Notifications.getInstance().show(Notifications.Type.WARNING, Notifications.Location.TOP_CENTER, "Điểm danh thất bại");
        } else if (themChamCong == 1) {
            Notifications.getInstance().show(Notifications.Type.SUCCESS, Notifications.Location.TOP_CENTER, "Điểm danh thành công");
        } else {
            Notifications.getInstance().show(Notifications.Type.WARNING, Notifications.Location.TOP_CENTER, "Bạn đã điểm danh rồi");
        }
        loadTable();
    }//GEN-LAST:event_btnDiemDanhActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private Model.ButtonAction btnDiemDanh;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel panel;
    private javax.swing.JScrollPane scroll;
    private javax.swing.JTable tbChamCong;
    // End of variables declaration//GEN-END:variables
}
