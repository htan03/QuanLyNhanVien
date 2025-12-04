package Model;

import com.formdev.flatlaf.FlatClientProperties;
import javax.swing.JButton;

public class ButtonAction extends JButton {

    public ButtonAction() {
        setFocusPainted(false);
        setContentAreaFilled(true);
        setOpaque(true);

        // Cài đặt mặc định
        putClientProperty(FlatClientProperties.STYLE, ""
                + "arc: 15;"
                + "borderWidth:0;"
                + "focusWidth: 0;"
                + "innerFocusWidth: 0;"
                + "margin: 5, 10, 5, 10;"
                + "background: #E0F7FA;" // màu nền mặc định xanh nhạt nhẹ
                + "hoverBackground: #B2EBF2;" // xanh nhạt hơn khi hover
        );
    }
}
