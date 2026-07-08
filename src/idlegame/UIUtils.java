package idlegame;

import javax.swing.JButton;
import java.awt.Color;

public class UIUtils {

    public static void styleButton(JButton button) {
        button.setForeground(Color.WHITE);
        button.setBackground(Color.DARK_GRAY);
        button.setFocusPainted(false);
        button.setRolloverEnabled(false);
    }
}