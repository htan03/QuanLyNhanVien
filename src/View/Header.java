package View;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Header extends javax.swing.JPanel {

    public Header() {
        initComponents();
        setOpaque(false);

        lbClose.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int result = javax.swing.JOptionPane.showConfirmDialog(
                        null,
                        "Bạn có muốn thoát không?",
                        "Thoát ?",
                        javax.swing.JOptionPane.OK_CANCEL_OPTION,
                        javax.swing.JOptionPane.WARNING_MESSAGE
                );
                if (result == javax.swing.JOptionPane.OK_OPTION) {
                    System.exit(0);  // Thoát chương trình
                }
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                lbClose.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                lbClose.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
            }
        });

        lbSettings.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                showSettingsMenu(e);
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                lbSettings.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                lbSettings.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
            }

            private void showSettingsMenu(MouseEvent e) {
                javax.swing.JPopupMenu popupMenu = new javax.swing.JPopupMenu();

                javax.swing.JMenuItem Info = new javax.swing.JMenuItem("Thông tin");
                javax.swing.JMenuItem settingsItem = new javax.swing.JMenuItem("Cài đặt");

                Info.addActionListener(evt -> {
                    javax.swing.JOptionPane.showMessageDialog(
                            null,
                            "Phần mềm Quản lý nhân viên. Phiên bản: 25.01",
                            "Thông tin",
                            javax.swing.JOptionPane.INFORMATION_MESSAGE
                    );
                });

                settingsItem.addActionListener(evt -> {
                    javax.swing.JOptionPane.showMessageDialog(
                            null,
                            "Đang mở cài đặt...",
                            "Cài đặt",
                            javax.swing.JOptionPane.INFORMATION_MESSAGE
                    );
                });

                popupMenu.add(Info);
                popupMenu.add(settingsItem);

                popupMenu.show(lbSettings, e.getX(), e.getY());
            }
        });

        PanelMoving.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                // Lưu lại vị trí chuột khi nhấn
                x = e.getXOnScreen();
                y = e.getYOnScreen();
            }
        });

        PanelMoving.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                java.awt.Window window = javax.swing.SwingUtilities.getWindowAncestor(Header.this);

                int newX = window.getX() + (e.getXOnScreen() - x);
                int newY = window.getY() + (e.getYOnScreen() - y);

                window.setLocation(newX, newY);

                x = e.getXOnScreen();
                y = e.getYOnScreen();
            }
        });
    }

    // Thêm phương thức setter vào Header.java
    public void setThongTinChaoMung(String hoTen, String vaiTro) {
        jLabel1.setText(" Xin chào " + hoTen + ". Vai trò: " + vaiTro);
    }

    private int x;
    private int y;

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(Color.decode("#00416A"));
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
        g2.fillRect(0, 0, 25, getHeight());
        g2.fillRect(getWidth() - 25, getHeight() - 25, getWidth(), getHeight());

        super.paintComponent(g);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        PanelMoving = new javax.swing.JPanel();
        lbClose = new javax.swing.JLabel();
        lbSettings = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setBackground(new java.awt.Color(255, 255, 255));
        setPreferredSize(new java.awt.Dimension(850, 35));

        PanelMoving.setOpaque(false);
        PanelMoving.setPreferredSize(new java.awt.Dimension(100, 35));

        lbClose.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbClose.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Resoucre/close.png"))); // NOI18N

        lbSettings.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Resoucre/settings.png"))); // NOI18N

        jLabel1.setFont(new java.awt.Font("Segoe UI", 2, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Resoucre/welcom.png"))); // NOI18N

        javax.swing.GroupLayout PanelMovingLayout = new javax.swing.GroupLayout(PanelMoving);
        PanelMoving.setLayout(PanelMovingLayout);
        PanelMovingLayout.setHorizontalGroup(
            PanelMovingLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelMovingLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 761, Short.MAX_VALUE)
                .addComponent(lbSettings)
                .addGap(10, 10, 10)
                .addComponent(lbClose)
                .addGap(5, 5, 5))
        );
        PanelMovingLayout.setVerticalGroup(
            PanelMovingLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lbClose, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE)
            .addComponent(lbSettings, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(PanelMoving, javax.swing.GroupLayout.DEFAULT_SIZE, 850, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(PanelMoving, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel PanelMoving;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel lbClose;
    private javax.swing.JLabel lbSettings;
    // End of variables declaration//GEN-END:variables
}
