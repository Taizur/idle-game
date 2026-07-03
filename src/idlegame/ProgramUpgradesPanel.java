package idlegame;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.BorderFactory;
import java.awt.Color;
import java.awt.GridLayout;

public class ProgramUpgradesPanel extends JPanel {
	private GameState state;
	private JLabel programPointsLabel;
	private JButton buyBetterIDEButton;
	private JButton buyErgonomicKeyboardButton;
	
	public ProgramUpgradesPanel(GameState state) {
		this.state = state;
		
		setBackground(Color.BLACK);
		setLayout(new GridLayout(0, 1, 0, 10));
		setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
	
		programPointsLabel = new JLabel("Program points: " + state.getProgramPoints());
		programPointsLabel.setForeground(Color.WHITE);
		
		
		//button for IDE upgrade
		buyBetterIDEButton = new JButton( "<html>" +
			    "<b>Better IDE</b><br>" +
			    "Junior Developers lines per second increases by 1.5x per level.<br>" +
			    "Level: " + state.getBetterIDELevel() + "<br>" +
			    "Cost: " + String.format("%.0f", state.getBetterIDEPrice()) + " Program Points" +
			    "</html>");
		styleButton(buyBetterIDEButton);
		
		buyBetterIDEButton.addActionListener(e -> {
			if (!state.canBuyBetterIDE()) {
				return;
			}
			state.buyBetterIDE();
			updateLabels();
		});
		

		
		
		//button to buy keyboard upgrade
		buyErgonomicKeyboardButton = new JButton( "<html><div style='text-align: center;'>"
			    + "Buy Ergonomic Keyboard: 4<br>"
			    + "Quadruples the output of Junior Devs"
			    + "</div></html>");
		styleButton(buyErgonomicKeyboardButton);
		
		buyErgonomicKeyboardButton.addActionListener(e -> {
			state.buyErgonomicKeyboard();
			updateLabels();
		});
		
		
		add(programPointsLabel);
		add(buyBetterIDEButton);
		add(buyErgonomicKeyboardButton);
		updateLabels();
	}
	
	
	
	//update the labels
	public void updateLabels() {
	    programPointsLabel.setText("Program points: " + state.getProgramPoints());

	    buyBetterIDEButton.setText(
	        "<html>" +
	        "<b>Better IDE</b><br>" +
	        "Junior Developers lines per second increases by 1.5x per level.<br>" +
	        "Level: " + state.getBetterIDELevel() + "<br>" +
	        "Cost: " + String.format("%.0f", state.getBetterIDEPrice()) + " Program Points" +
	        "</html>"
	    );

	    buyBetterIDEButton.setEnabled(state.getProgramPoints() >= state.getBetterIDEPrice());

	    if (state.getErgonomicKeyboard()) {
	        buyErgonomicKeyboardButton.setText("Buy Ergonomic Keyboard: Purchased.");
	        buyErgonomicKeyboardButton.setEnabled(false);
	    } else {
	        buyErgonomicKeyboardButton.setText(
	            "<html><div style='text-align: center;'>"
	            + "Buy Ergonomic Keyboard: 4<br>"
	            + "Quadruples the output of Junior Devs"
	            + "</div></html>"
	        );
	        buyErgonomicKeyboardButton.setEnabled(true);
	    }
	}
	
	
	
	//method to set the button styles
	private void styleButton(JButton button) {
	    button.setForeground(Color.WHITE);
	    button.setBackground(Color.DARK_GRAY);
	    button.setFocusPainted(false);
	    button.setRolloverEnabled(false);
	}
}
