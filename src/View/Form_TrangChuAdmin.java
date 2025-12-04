package View;

import Model.Model_Card;
import Model.TaiKhoan;
import Model_DAO.ChamCongDao;
import Model_DAO.DBConnect;
import com.formdev.flatlaf.FlatClientProperties;
import com.sun.jdi.connect.spi.Connection;
import java.beans.Statement;
import javax.swing.ImageIcon;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class Form_TrangChuAdmin extends javax.swing.JPanel {

    public Form_TrangChuAdmin(TaiKhoan tk) {
        initComponents();
        init();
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

        loadChamCongHomNay();
        loadCards();
    }

    private void loadCards() {
        int tongNhanVien = Model_DAO.NhanVienDao.ListNhanVien().size();
        int tongPhongBan = Model_DAO.PhongBanDao.ListPhongBan().size();
        int tongChamCong = Model_DAO.ChamCongDao.soLuongChamCongHomNay();
        int soDiTre = Model_DAO.ChamCongDao.soLuongDiTreHomNay();

        cNhanVien.setData(new Model_Card(
                new ImageIcon(getClass().getResource("/Resoucre/user.png")),
                "Tổng nhân viên", String.valueOf(tongNhanVien)
        ));

        cPhongBan.setData(new Model_Card(
                new ImageIcon(getClass().getResource("/Resoucre/phongban.png")),
                "Số phòng ban", String.valueOf(tongPhongBan)
        ));

        cChamCong.setData(new Model_Card(
                new ImageIcon(getClass().getResource("/Resoucre/chamcong.png")),
                "Chấm công hôm nay", String.valueOf(tongChamCong)
        ));

        cVang.setData(new Model_Card(
                new ImageIcon(getClass().getResource("/Resoucre/ditre.png")),
                "Đi trễ hôm nay", String.valueOf(soDiTre)
        ));
    }

    private void loadChamCongHomNay() {
        DefaultTableModel model = (DefaultTableModel) tbChamCong.getModel();
        model.setRowCount(0); // Xoá dữ liệu cũ

        for (Object[] row : ChamCongDao.loadChamCongHomNay()) {
            model.addRow(row);
        }

        // Căn giữa tất cả các cột
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

        for (int i = 0; i < tbChamCong.getColumnCount(); i++) {
            tbChamCong.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        // Căn giữa tiêu đề cột (tuỳ chọn)
        ((DefaultTableCellRenderer) tbChamCong.getTableHeader().getDefaultRenderer())
                .setHorizontalAlignment(SwingConstants.CENTER);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLayeredPane1 = new javax.swing.JLayeredPane();
        cNhanVien = new View.Card();
        cPhongBan = new View.Card();
        cChamCong = new View.Card();
        cVang = new View.Card();
        panel = new javax.swing.JPanel();
        scroll = new javax.swing.JScrollPane();
        tbChamCong = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();

        setOpaque(false);

        jLayeredPane1.setPreferredSize(new java.awt.Dimension(665, 110));
        jLayeredPane1.setLayout(new java.awt.GridLayout(1, 0, 10, 0));

        cNhanVien.setColor1(new java.awt.Color(25, 165, 210));
        cNhanVien.setColor2(new java.awt.Color(3, 19, 86));
        jLayeredPane1.add(cNhanVien);

        cPhongBan.setColor1(new java.awt.Color(25, 165, 210));
        cPhongBan.setColor2(new java.awt.Color(3, 19, 86));
        jLayeredPane1.add(cPhongBan);

        cChamCong.setColor1(new java.awt.Color(25, 165, 210));
        cChamCong.setColor2(new java.awt.Color(3, 19, 86));
        jLayeredPane1.add(cChamCong);

        cVang.setColor1(new java.awt.Color(25, 165, 210));
        cVang.setColor2(new java.awt.Color(3, 19, 86));
        jLayeredPane1.add(cVang);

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
                .addComponent(scroll, javax.swing.GroupLayout.PREFERRED_SIZE, 501, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel2.setText("Danh sách chấm công hôm nay");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLayeredPane1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLayeredPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addGap(8, 8, 8)
                .addComponent(panel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private View.Card cChamCong;
    private View.Card cNhanVien;
    private View.Card cPhongBan;
    private View.Card cVang;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLayeredPane jLayeredPane1;
    private javax.swing.JPanel panel;
    private javax.swing.JScrollPane scroll;
    private javax.swing.JTable tbChamCong;
    // End of variables declaration//GEN-END:variables
}
