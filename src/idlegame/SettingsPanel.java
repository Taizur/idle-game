package idlegame;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.BorderFactory;
import java.awt.Color;
import java.awt.GridLayout;

public class SettingsPanel extends JPanel{
	private GameState state;
	private JButton newSaveButton;
	
	public SettingsPanel(GameState state) {
		this.state = state;
		
		setBackground(Color.BLACK);
		setLayout(new GridLayout(0, 1, 0, 10));
		setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
		
		//create button for newSave
		newSaveButton = new JButton("Create New Save");
		styleButton(newSaveButton);

		newSaveButton.addActionListener(e -> {
		    state.newSave();
		});

		add(newSaveButton);
	}
	
	//helper method to set button style
	private void styleButton(JButton button) {
	    button.setForeground(Color.WHITE);
	    button.setBackground(Color.DARK_GRAY);
	    button.setFocusPainted(false);
	    button.setRolloverEnabled(false);
	}
}
