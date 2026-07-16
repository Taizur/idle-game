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
    private JButton buyMaxJuniorDevButton;
    private JButton buyMaxSeniorDevButton;
    private JLabel seniorDevsLabel;
	private JLabel aiProgressLabel;
	private JLabel programProgressLabel;
	private JLabel aiLabel;
    
    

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
		
		seniorDevsLabel = new JLabel("Senior Devlopers: " + state.getNumSeniorDevs());
		seniorDevsLabel.setForeground(Color.WHITE);

		aiLabel = new JLabel("Current AI Count: 0");
		aiLabel.setForeground(Color.WHITE);
		aiLabel.setVisible(state.getAiServerFarmUnlocked());

		aiProgressLabel = new JLabel("AI Research Progress: " + String.format("%.1f%%",(state.getBuildAiProgress() / state.getAiProgressNeeded()) * 100));
		aiProgressLabel.setForeground(Color.WHITE);
		aiProgressLabel.setVisible(state.getAiServerFarmUnlocked());

		programProgressLabel = new JLabel("Program Creation progress: " + String.format("%.1f%%", (state.getAutomatedProgramProgress() / state.getProgramProgressNeeded()) * 100));
		programProgressLabel.setForeground(Color.WHITE);
		programProgressLabel.setVisible(state.getAiServerFarmUnlocked());

		statsPanel.add(linesLabel);
		statsPanel.add(perSecondLabel);
		statsPanel.add(devsLabel);
		statsPanel.add(modifierLabel);
		statsPanel.add(seniorDevsLabel);
		statsPanel.add(aiLabel);
		statsPanel.add(aiProgressLabel);
		statsPanel.add(programProgressLabel);
		
		
		JPanel juniorDevRow = new JPanel(new BorderLayout(10,0));
		juniorDevRow.setBackground(Color.BLACK);
		
		JPanel seniorDevRow = new JPanel(new BorderLayout(10, 0));
		seniorDevRow.setBackground(Color.BLACK);

		//create buttons and add to pannels

		//junior dev button
		hireJuniorDevButton = new JButton("Hire a Junior Developer: " + state.getDevPrice());
		UIUtils.styleButton(hireJuniorDevButton);
				
		hireJuniorDevButton.addActionListener(e -> {
			state.hireDev();
			updateLabels();
		});
		
		//max junior dev button
		buyMaxJuniorDevButton = new JButton("Buy Max");
		UIUtils.styleButton(buyMaxJuniorDevButton);
		buyMaxJuniorDevButton.setPreferredSize(new java.awt.Dimension(120,45));
		buyMaxJuniorDevButton.setVisible(true);
		
		buyMaxJuniorDevButton.addActionListener(e -> {
			state.buyMaxJuniorDevs();
			updateLabels();
		});
		
		//senior dev button
		purchaseSeniorDevButton = new JButton("Hire a senior Developer: " + state.getSeniorDevPrice());
		UIUtils.styleButton(purchaseSeniorDevButton);
		
		purchaseSeniorDevButton.addActionListener(e -> {				
				state.purchaseSeniorDev();
		});
		
		//max Senior dev button
		buyMaxSeniorDevButton = new JButton("Buy Max");
		UIUtils.styleButton(buyMaxSeniorDevButton);
		buyMaxSeniorDevButton.setPreferredSize(new java.awt.Dimension(120,45));
		
		buyMaxSeniorDevButton.addActionListener(e -> {
			state.buyMaxSeniorDevs();
			updateLabels();
		});
		
		buttonPanel.add(juniorDevRow);
		buttonPanel.add(seniorDevRow);
		
		//button for creating a program (prestige)
		createProgramButton = new JButton("Create program: " + state.getCreateProgramPrice() + " lines");
		UIUtils.styleButton(createProgramButton);
		createProgramButton.setToolTipText("Resets current progress and awards Program Points.");
				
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

			int choice = JOptionPane.showConfirmDialog(
					this,
					"""
							Are you sure you would like to launch a new startup?
							This will reset your current progress.
							You will gain a new resource: Startup Capital.
							Create new Startup?
							""",
						"Launch startup?",
					JOptionPane.YES_NO_OPTION
			);
			if ((choice == JOptionPane.YES_OPTION) && (state.getLifetimeProgramPoints() >= state.getLaunchStartupPrice())) {
				state.launchStartup();
				updateLabels();
			}
		});
		
		juniorDevRow.add(hireJuniorDevButton, BorderLayout.CENTER);
		juniorDevRow.add(buyMaxJuniorDevButton, BorderLayout.EAST);
		
		seniorDevRow.add(purchaseSeniorDevButton, BorderLayout.CENTER);
		seniorDevRow.add(buyMaxSeniorDevButton, BorderLayout.EAST);
		
		prestigeButtonsPanel.add(createProgramButton);
		prestigeButtonsPanel.add(launchStartupButton);
    }
		
    
    public void updateLabels() {
        boolean canLaunchStartup = state.getLifetimeProgramPoints() >= state.getLaunchStartupPrice();
        String launchStartupColor = canLaunchStartup ? "white" : "#A9A9A9";

        linesLabel.setText(String.format("Lines of code: %.1f", state.getLines()));

		if (!state.getFocusAiModeEnabled()) {
			perSecondLabel.setText(String.format("Lines per second: %.1f", state.getLinesPerSecond()));
		} else {
			perSecondLabel.setText("Lines per second: 0");
		}
        devsLabel.setText("Junior Developers: " + state.getNumJuniorDevs());
        modifierLabel.setText(String.format(
				"Each Junior Developer producing %.1f lines per second.",
				state.getDevsMultiplier() * state.getGlobalMultiplier()
		));
        seniorDevsLabel.setText("Senior Devlopers: " + state.getNumSeniorDevs());
        seniorDevsLabel.setVisible(state.getUnlockedSeniorDevs());

        hireJuniorDevButton.setText(String.format("Hire Junior Dev: %.1f", state.getDevPrice()) + " lines");
        hireJuniorDevButton.setEnabled(state.getLines() >= state.getDevPrice());

        createProgramButton.setText(String.format("Create program: %.1f", state.getCreateProgramPrice()) + " lines.");
        createProgramButton.setEnabled(state.getLines() >= state.getCreateProgramPrice());
        
        purchaseSeniorDevButton.setVisible(state.getUnlockedSeniorDevs());
        purchaseSeniorDevButton.setText("Hire a senior developer: " + state.getSeniorDevPrice());
        
        
        if (state.getLines() >= state.getSeniorDevPrice()) {
        		purchaseSeniorDevButton.setEnabled(true);
        } else {
        		purchaseSeniorDevButton.setEnabled(false);
        }
        
        
        
        if (state.getUnlockedSeniorDevs()) {
        		buyMaxSeniorDevButton.setVisible(true);
        		if (state.getLines() >= state.getSeniorDevPrice()) {
        			buyMaxSeniorDevButton.setEnabled(true);
        		} else {
        			buyMaxSeniorDevButton.setEnabled(false);
        		}
        } else {
        		buyMaxSeniorDevButton.setVisible(false);
        }
        
        if (state.getLines() >= state.getDevPrice()) {
        		buyMaxJuniorDevButton.setEnabled(true);
        } else {
        		buyMaxJuniorDevButton.setEnabled(false);
        }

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

		aiProgressLabel.setText(("AI Research Progress: " + String.format("%.1f%%",(state.getBuildAiProgress() / state.getAiProgressNeeded()) * 100)));

		aiLabel.setText("Current AI Count: " + state.getNumAI());

		programProgressLabel.setText("Program Creation progress: " + String.format("%.1f%%", (state.getAutomatedProgramProgress() / state.getProgramProgressNeeded()) * 100));
    }
    
    
    
}