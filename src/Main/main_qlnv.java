package Main;

import Model.EventMenuSelected;
import Model.Model_Menu;
import Model.NhanVien;
import Model.TaiKhoan;
import Model_DAO.NhanVienDao;
import View.Form_BangLuong;
import View.Form_DangNhap;
import View.Form_NhanVien;
import View.Form_PhongBan;
import View.Form_TaiKhoan;
import View.Form_ThongTinTaiKhoan;
import View.Form_TrangChu;
import View.Form_TrangChuAdmin;
import View.Header;
import com.formdev.flatlaf.FlatLaf;
import com.formdev.flatlaf.fonts.roboto.FlatRobotoFont;
import com.formdev.flatlaf.themes.FlatMacLightLaf;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JComponent;
import javax.swing.JOptionPane;
import javax.swing.Timer;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import raven.popup.GlassPanePopup;
import raven.toast.Notifications;

public class main_qlnv extends javax.swing.JFrame {

    private Form_ThongTinTaiKhoan ftttk;
    private TaiKhoan taiKhoan;
    private Form_TrangChu ftc;
    private Form_TrangChuAdmin ftca;

    private void phanQuyenMenu() {
        String vaiTro = taiKhoan.getVaiTro();
        if (!"Admin".equalsIgnoreCase(vaiTro)) {
            // Nếu không phải admin thì ẩn các chức năng quản lý

            menuPanel.hideMenuByName("Nhân viên");
            menuPanel.hideMenuByName("Phòng ban");
            menuPanel.hideMenuByName("Bảng lương");
            menuPanel.hideMenuByName("Tài khoản");
        }
    }

    public Header getHeader() {
        return header1;
    }

    public TaiKhoan getTaiKhoan() {
        return taiKhoan;
    }

    public main_qlnv(TaiKhoan tk) {
        this.taiKhoan = tk;
        initComponents();
        setBackground(new Color(0, 0, 0, 0));
        GlassPanePopup.install(this);
        Notifications.getInstance().setJFrame(this);
        phanQuyenMenu();

        ftttk = new Form_ThongTinTaiKhoan(this);
        if ("Admin".equalsIgnoreCase(tk.getVaiTro())) {
            ftca = new Form_TrangChuAdmin(tk); // cần chắc chắn bạn đã tạo class này
        } else {
            ftc = new Form_TrangChu(tk);
        }

        NhanVien nv = NhanVienDao.getNhanVienTheoMa(tk.getMaNhanVien());
        if (nv != null) {
            header1.setThongTinChaoMung(nv.getHoTen(), tk.getVaiTro());
        }

        menuPanel.initMoving(main_qlnv.this);
        menuPanel.addEventMenuSelected(new EventMenuSelected() {
            @Override
            public void selected(int index) {
                Model_Menu menu = menuPanel.getMenuAt(index);
                if (menu == null) {
                    return;
                }

                String name = menu.getName();

                switch (name) {
                    case "Trang chủ":
                        if ("Admin".equalsIgnoreCase(taiKhoan.getVaiTro())) {
                            ftca = new Form_TrangChuAdmin(taiKhoan);
                            setForm(ftca);
                        } else {
                            setForm(new Form_TrangChu(taiKhoan));
                        }
                        break;

                    case "Nhân viên":
                        setForm(new Form_NhanVien());
                        break;

                    case "Phòng ban":
                        setForm(new Form_PhongBan());
                        break;

                    case "Bảng lương":
                        setForm(new Form_BangLuong());
                        break;

                    case "Tài khoản":
                        setForm(new Form_TaiKhoan());
                        break;

                    case "Thông tin tài khoản":
                        ftttk.setThongTinTaiKhoan(taiKhoan);  // truyền thông tin tài khoản
                        setForm(ftttk);
                        break;

                    case "Đăng xuất":
                        int confirm = JOptionPane.showConfirmDialog(
                                main_qlnv.this,
                                "Bạn chắc chắn muốn đăng xuất?",
                                "Xác nhận đăng xuất",
                                JOptionPane.YES_NO_OPTION,
                                JOptionPane.QUESTION_MESSAGE
                        );
                        if (confirm == JOptionPane.YES_OPTION) {
                            Notifications.getInstance().show(
                                    Notifications.Type.INFO,
                                    Notifications.Location.TOP_CENTER,
                                    "Đang đăng xuất..."
                            );

                            Timer timer = new Timer(2000, e -> {
                                new Form_DangNhap().setVisible(true);
                                dispose();
                            });
                            timer.setRepeats(false);
                            timer.start();
                        }
                        break;

                    default:
                        break;
                }
            }
        });

        if ("Admin".equalsIgnoreCase(tk.getVaiTro())) {
            setForm(ftca);
        } else {
            setForm(ftc);
        }
    }

    private void setForm(JComponent com) {
        mainPanel.removeAll();
        mainPanel.add(com);
        mainPanel.repaint();
        mainPanel.revalidate();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelBorder1 = new View.PanelBorder();
        mainPanel = new javax.swing.JPanel();
        menuPanel = new View.MenuPanel();
        header1 = new View.Header();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        setUndecorated(true);

        panelBorder1.setBackground(new java.awt.Color(246, 246, 246));

        mainPanel.setBackground(new java.awt.Color(246, 246, 246));
        mainPanel.setOpaque(false);
        mainPanel.setLayout(new java.awt.BorderLayout());

        javax.swing.GroupLayout panelBorder1Layout = new javax.swing.GroupLayout(panelBorder1);
        panelBorder1.setLayout(panelBorder1Layout);
        panelBorder1Layout.setHorizontalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelBorder1Layout.createSequentialGroup()
                .addComponent(menuPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(panelBorder1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(header1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
        );
        panelBorder1Layout.setVerticalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelBorder1Layout.createSequentialGroup()
                        .addComponent(header1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(mainPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 665, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(menuPanel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelBorder1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelBorder1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) throws UnsupportedLookAndFeelException {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(main_qlnv.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(main_qlnv.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(main_qlnv.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(main_qlnv.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        FlatRobotoFont.install();
        FlatLaf.registerCustomDefaultsSource("Model");
        UIManager.put("defaultFont", new Font("Roboto", Font.PLAIN, 13));
        UIManager.setLookAndFeel(new FlatMacLightLaf());
        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Form_DangNhap().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private View.Header header1;
    private javax.swing.JPanel mainPanel;
    private View.MenuPanel menuPanel;
    private View.PanelBorder panelBorder1;
    // End of variables declaration//GEN-END:variables
}
