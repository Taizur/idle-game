package idlegame;

import javax.swing.*;
import java.awt.*;

public class StartupUpgradesPanel extends JPanel{
	
	private GameState state;
	private JLabel startupCapitalLabel;
	private JButton unlockSeniorDevs;
	private JPanel aiServerFarmPanel;
	private JButton purchaseAiServerFarmButton;
	private JButton focusAiMode;
	private JButton ideAiIntegrationButton;
	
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



		aiServerFarmPanel = new JPanel();
		aiServerFarmPanel.setBackground(Color.BLACK);
		aiServerFarmPanel.setLayout(new BorderLayout());

		purchaseAiServerFarmButton = new JButton();
		UIUtils.styleButton(purchaseAiServerFarmButton);

		purchaseAiServerFarmButton.addActionListener(e -> {
			state.purchaseAiServerFarm();
		});

		focusAiMode = new JButton("AI Research Mode: OFF");
		UIUtils.styleButton(focusAiMode);
		Dimension focusButtonSize = new Dimension (200, 40);
		focusAiMode.setPreferredSize(focusButtonSize);
		focusAiMode.setMinimumSize(focusButtonSize);
		focusAiMode.setMaximumSize(focusButtonSize);

		focusAiMode.addActionListener(e -> {
			state.toggleAiMode();
		});

		ideAiIntegrationButton = new JButton();
		UIUtils.styleButton(ideAiIntegrationButton);

		ideAiIntegrationButton.addActionListener(e -> {
			state.purchaseIdeAiIntegration();
			updateLabels();
		});





		add(unlockSeniorDevs);
		add(aiServerFarmPanel);
		aiServerFarmPanel.add(purchaseAiServerFarmButton, BorderLayout.CENTER);
		aiServerFarmPanel.add(focusAiMode, BorderLayout.EAST);
		add(ideAiIntegrationButton);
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


		if (state.getAiServerFarmUnlocked()) {
			purchaseAiServerFarmButton.setText("AI Server Farm purchased.");
			purchaseAiServerFarmButton.setEnabled(false);
		} else {
			purchaseAiServerFarmButton.setText("Purchase an AI server farm: 3 Startup Capital");
			purchaseAiServerFarmButton.setEnabled(state.getStartupCapital() >= 3);
		}

		if (state.getFocusAiModeEnabled()) {
			focusAiMode.setText("AI Research Mode: ON");
		} else {
			focusAiMode.setText("AI Research Mode: OFF");
		}

		ideAiIntegrationButton.setEnabled(state.getStartupCapital() >= 3);

		if (state.getIdeAiIntegrationUnlocked()) {
			ideAiIntegrationButton.setText("IDE AI integration purchased.");
		} else {
			ideAiIntegrationButton.setText("""
			<html>
			Purchase IDE–AI Integration: 3 Startup Capital<br>
			Applies Better IDE and Ergonomic Keyboard upgrades to AI Research.
			</html>
			""");
		}

	}
}
