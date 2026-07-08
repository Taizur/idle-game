package idlegame;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.BorderLayout;
import javax.swing.BorderFactory;
import java.awt.GridLayout;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JOptionPane;

public class MainPanel extends JPanel {

    private GameState state;
    private JPanel statsPanel;
    private JPanel buttonPanel;
    private JPanel topPanel;
    private JPanel prestigeButtonsPanel;
    private JLabel linesLabel;
    private JLabel perSecondLabel;
    private JLabel devsLabel;
    private JLabel modifierLabel;
    private JButton hireJuniorDevButton;
    private JButton createProgramButton;
    private JButton launchStartupButton;
    private JButton purchaseSeniorDevButton;
    
    

    public MainPanel(GameState state) {
        this.state = state;

        setBackground(Color.BLACK);
        setLayout(new BorderLayout(0, 20));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        statsPanel = new JPanel();
		statsPanel.setBackground(Color.BLACK);
		statsPanel.setLayout(new GridLayout(0, 1, 0, 8));
		
		buttonPanel = new JPanel();
		buttonPanel.setBackground(Color.BLACK);
		buttonPanel.setLayout(new GridLayout(0,1,0,10));
		
		topPanel = new JPanel();
		topPanel.setBackground(Color.BLACK);
		topPanel.setLayout(new BorderLayout());
		
		prestigeButtonsPanel = new JPanel();
		prestigeButtonsPanel.setBackground(Color.BLACK);
		prestigeButtonsPanel.setLayout(new GridLayout(0,1,0,10));
		
		add(buttonPanel, BorderLayout.SOUTH);
		add(topPanel, BorderLayout.NORTH);
		
		topPanel.add(statsPanel, BorderLayout.WEST);
		topPanel.add(prestigeButtonsPanel, BorderLayout.EAST);
		
		linesLabel = new JLabel("Lines of code: 0");
		linesLabel.setForeground(Color.WHITE);

		perSecondLabel = new JLabel("Lines per second: " + state.getLinesPerSecond());
		perSecondLabel.setForeground(Color.WHITE);

		devsLabel = new JLabel("Junior Developers: " + state.getNumJuniorDevs());
		devsLabel.setForeground(Color.WHITE);

		modifierLabel = new JLabel("Each Junior Developer producing " + state.getDevsMultiplier() +" lines per second.");
		modifierLabel.setForeground(Color.WHITE);
		
		statsPanel.add(linesLabel);
		statsPanel.add(perSecondLabel);
		statsPanel.add(devsLabel);
		statsPanel.add(modifierLabel);
		
		
		//create buttons and add to pannels
		
		//junior dev button
		hireJuniorDevButton = new JButton("Hire a Junior Developer: " + state.getDevPrice());
		UIUtils.styleButton(hireJuniorDevButton);
				
		hireJuniorDevButton.addActionListener(e -> {
			state.hireDev();
			updateLabels();
		});
		
		//senior dev button
		purchaseSeniorDevButton = new JButton("Hire a senior Developer: " + state.getSeniorDevPrice());
		UIUtils.styleButton(purchaseSeniorDevButton);
		
		purchaseSeniorDevButton.addActionListener(e -> {				
				state.purchaseSeniorDev();
		});
		
		buttonPanel.add(hireJuniorDevButton);
		buttonPanel.add(purchaseSeniorDevButton);
		
		//button for creating a program (prestige)
		createProgramButton = new JButton("Create program: " + state.getCreateProgramPrice() + " lines");
		UIUtils.styleButton(createProgramButton);
				
		createProgramButton.addActionListener(e -> {
			if (!state.canCreateProgram()) {
				return;
			}
					
			int pointsGained = state.calculateProgramPoints();
					
			int choice = JOptionPane.showConfirmDialog(
					this,
					"Are you sure you want to create a program?\n\n" +
					"This will reset your current progress.\n" +
					"You will gain " + pointsGained + " program points.\n" +
					"Program points can be spent on permanent upgrades.\n",
					"Create Program?",
					JOptionPane.YES_NO_OPTION
					);
			if (choice == JOptionPane.YES_OPTION) {
				state.createProgram();
				updateLabels();
			}
		});
		
		//button for launch startup, 2nd Prestige
		launchStartupButton = new JButton( "<html><div style='text-align: center;'>"
			    + "Launch Startup<br>"
			    + "Requires 15 total programs created<br>"
			    + "Programs created: " + state.getLifetimeProgramPoints() + "/" + state.getLaunchStartupPrice()
			    + "</div></html>");
		UIUtils.styleButton(launchStartupButton);
		
		launchStartupButton.addActionListener(e -> {
			if (state.getLifetimeProgramPoints() >= state.getLaunchStartupPrice()) {
				state.launchStartup();
				updateLabels();
			}
		});
		
		prestigeButtonsPanel.add(createProgramButton);
		prestigeButtonsPanel.add(launchStartupButton);
    }
    
    public void updateLabels() {
        boolean canLaunchStartup = state.getLifetimeProgramPoints() >= state.getLaunchStartupPrice();
        String launchStartupColor = canLaunchStartup ? "white" : "#A9A9A9";

        linesLabel.setText(String.format("Lines of code: %.1f", state.getLines()));
        perSecondLabel.setText("Lines per second: " + state.getLinesPerSecond());
        devsLabel.setText("Junior Developers: " + state.getNumJuniorDevs());
        modifierLabel.setText("Each Junior Developer producing " + state.getDevsMultiplier() + " lines per second.");

        hireJuniorDevButton.setText(String.format("Hire Junior Dev: %.1f", state.getDevPrice()) + " lines");
        hireJuniorDevButton.setEnabled(state.getLines() >= state.getDevPrice());

        createProgramButton.setText(String.format("Create program: %.1f", state.getCreateProgramPrice()) + " lines.");
        createProgramButton.setEnabled(state.getLines() >= state.getCreateProgramPrice());
        
        purchaseSeniorDevButton.setVisible(state.getUnlockedSeniorDevs());
        purchaseSeniorDevButton.setText("Purchase a senior developer: " + state.getSeniorDevPrice());

        launchStartupButton.setText(
                "<html><center>"
                + "<font color='" + launchStartupColor + "'>"
                + "Launch Startup<br>"
                + "Requires " + state.getLaunchStartupPrice() + " total programs created<br>"
                + "Programs created: " + state.getLifetimeProgramPoints() + "/" + state.getLaunchStartupPrice()
                + "</font>"
                + "</center></html>"
        );

        launchStartupButton.setEnabled(canLaunchStartup);
    }
}