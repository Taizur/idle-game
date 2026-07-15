package idlegame;

import javax.swing.JPanel;
import javax.swing.BorderFactory;
import java.awt.Color;
import java.awt.GridLayout;
import javax.swing.JLabel;
import javax.swing.JButton;

public class StartupUpgradesPanel extends JPanel{
	
	private GameState state;
	private JLabel startupCapitalLabel;
	private JButton unlockSeniorDevs;
	
	public StartupUpgradesPanel(GameState state) {
		this.state = state;
		
		setBackground(Color.BLACK);
		setLayout(new GridLayout(0, 1, 0, 10));
		setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
		
		startupCapitalLabel = new JLabel("Startup Capital :" + state.getStartupCapital());
		startupCapitalLabel.setForeground(Color.WHITE);
		
		add(startupCapitalLabel);
		
		
		unlockSeniorDevs = new JButton();
		UIUtils.styleButton(unlockSeniorDevs);
		unlockSeniorDevs.setText("Unlock Senior devs: cost 1 startup capital");
		
		unlockSeniorDevs.addActionListener(e -> {
			if (!state.getUnlockedSeniorDevs()) {
				state.purchaseUnlockSeniorDevs();
			}
		});
		
		add(unlockSeniorDevs);
		
	}
	
	
	public void updateLabels() {
		startupCapitalLabel.setText("Startup Capital : " + state.getStartupCapital());
		if (state.getUnlockedSeniorDevs()) {
			unlockSeniorDevs.setEnabled(false);
			unlockSeniorDevs.setText("Senior devs unlocked.");
		}
		else if (state.getStartupCapital() > 0) {
			unlockSeniorDevs.setEnabled(true);
		} else {
			unlockSeniorDevs.setEnabled(false);
		}
	}
}
