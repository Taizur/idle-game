package idlegame;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.BorderFactory;
import java.awt.Color;
import java.awt.GridLayout;
import javax.swing.JButton;

public class ProgramUpgradesPanel extends JPanel {
	
	private GameState state;
	private JLabel programPointsLabel;
	private JButton buyBetterIDEButton;
	private JButton buyErgonomicKeyboardButton;
	private JButton rentOfficeButton;

	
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
		UIUtils.styleButton(buyBetterIDEButton);
		
		buyBetterIDEButton.addActionListener(e -> {
			if (!state.canBuyBetterIDE()) {
				return;
			}
			state.buyBetterIDE();
			updateLabels();
		});
		

		
		
		//button to buy keyboard upgrade
		buyErgonomicKeyboardButton = new JButton( "<html><div style='text-align: center;'>"
			    + "Buy Ergonomic Keyboard: 3<br>"
			    + "Quadruples the output of Junior Devs"
			    + "</div></html>");
		UIUtils.styleButton(buyErgonomicKeyboardButton);
		
		buyErgonomicKeyboardButton.addActionListener(e -> {
			state.buyErgonomicKeyboard();
			updateLabels();
		});
		
		//rent office button
		rentOfficeButton = new JButton("<html>Rent an office: 4<br>Gives a 4x multiplier to lines per second.</html>");
		UIUtils.styleButton(rentOfficeButton);
		rentOfficeButton.addActionListener(e -> {
			state.rentOffice();
		});
		
		
		
		add(programPointsLabel);
		add(buyBetterIDEButton);
		add(buyErgonomicKeyboardButton);
		add(rentOfficeButton);
		updateLabels();
	}
	
	
			
	
	
	
	//update the labels
	public void updateLabels() {
		if (state.getOfficeRented()) {
			rentOfficeButton.setText("Office has been rented.");
			rentOfficeButton.setEnabled(false);
		} 
		else if (state.getProgramPoints() >= 4) {
			rentOfficeButton.setEnabled(true);
			rentOfficeButton.setText("<html>Rent an office: 4<br>Gives a 4x multiplier to lines per second.</html>");
		} else {
			rentOfficeButton.setEnabled(false);
			rentOfficeButton.setText("<html>Rent an office: 4<br>Gives a 4x multiplier to lines per second.</html>");
		}
		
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
	        buyErgonomicKeyboardButton.setText("Ergonomic Keyboard purchased.");
	        buyErgonomicKeyboardButton.setEnabled(false);
	    } 
	    else if (state.getProgramPoints() >= 3) {
	    		buyErgonomicKeyboardButton.setEnabled(true);
				buyErgonomicKeyboardButton.setText( "<html><div style='text-align: center;'>"
						+ "Buy Ergonomic Keyboard: 3<br>"
						+ "Quadruples the output of Junior Devs"
						+ "</div></html>");
	    } else {
	    		buyErgonomicKeyboardButton.setEnabled(false);
			buyErgonomicKeyboardButton.setText( "<html><div style='text-align: center;'>"
					+ "Buy Ergonomic Keyboard: 3<br>"
					+ "Quadruples the output of Junior Devs"
					+ "</div></html>");
	    }
	}
}
