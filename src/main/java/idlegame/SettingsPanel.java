package idlegame;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.BorderFactory;
import java.awt.Color;
import java.awt.GridLayout;
import javax.swing.JOptionPane;

public class SettingsPanel extends JPanel{
	private GameState state;
	private JButton newSaveButton;
	private Runnable returnToMainCallback;
	
	public SettingsPanel(GameState state, Runnable returnToMainCallback) {
		this.state = state;
		this.returnToMainCallback = returnToMainCallback;
		
		setBackground(Color.BLACK);
		setLayout(new GridLayout(0, 1, 0, 10));
		setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
		
		//create button for newSave
		newSaveButton = new JButton("Create New Save");
		UIUtils.styleButton(newSaveButton);

		newSaveButton.addActionListener(e -> {
			int choice = JOptionPane.showConfirmDialog(
					this,
					"Are you sure you want to create a new save?\n\n"
					+ "This will permanently reset your current progress.",
					"Create New Save?",
					JOptionPane.YES_NO_OPTION
			);
			
			if (choice == JOptionPane.YES_OPTION) {
				state.newSave();
				returnToMainCallback.run();
			}
		});

		add(newSaveButton);
	}

	public void updateLabels() {
		/*
	Placeholder method in case I need to update labels in the future.
	 */
	}

}
