package idlegame;

import javax.swing.*;
import java.awt.*;

public class Main {
	public static void main(String[] args) {
        UIManager.put("ToolTip.background", Color.DARK_GRAY);
		UIManager.put("ToolTip.foreground", Color.WHITE);
		UIManager.put("ToolTip.font", new Font("SansSerif", Font.PLAIN, 13));
		UIManager.put(
				"ToolTip.border",
				BorderFactory.createLineBorder(new Color(90, 90, 90))
		);
		ToolTipManager.sharedInstance().setInitialDelay(1000);

		SwingUtilities.invokeLater(() -> {
			GameWindow window = new GameWindow();
			window.setVisible(true);
		});

	
		}
}


