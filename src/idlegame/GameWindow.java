package idlegame;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.GridLayout;
import javax.swing.Timer;
import javax.swing.BorderFactory;
import java.awt.BorderLayout;
import javax.swing.JOptionPane;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JTabbedPane;



public class GameWindow extends JFrame {
	
	GameState state = new GameState();
	
	private JPanel mainPanel;
	private JPanel statsPanel;
	private JPanel buttonPanel;
	private JLabel linesLabel;
	private JLabel perSecondLabel;
	private JLabel devsLabel;
	private JButton hireJuniorDevButton;
	private Timer gameTimer;
	private JButton createProgramButton;
	private JPanel topPanel;
	private JTabbedPane tabbedPane;
	private ProgramUpgradesPanel upgradesPanel;
	private JLabel modifierLabel;
	private JPanel settingsPanel;
	private JButton newSaveButton;
	private JPanel startupPanel;
	private JButton launchStartupButton;
	private JPanel prestigeButtonsPanel;
	
	
	
	public GameWindow() {
		state.loadGame();
		
		//Make the window
		setTitle("Idle Coding Empire");
		setSize(800, 500);
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		setLayout(new BorderLayout());
		
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				state.saveGame();
				dispose();
				System.exit(0);
			}
		});
		
		
		
		//make panels
		mainPanel = new JPanel();
		mainPanel.setBackground(Color.BLACK);
		mainPanel.setLayout(new BorderLayout(0, 20));
		mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
		
		statsPanel = new JPanel();
		statsPanel.setBackground(Color.BLACK);
		statsPanel.setLayout(new GridLayout(0, 1, 0, 8));
		
		buttonPanel = new JPanel();
		buttonPanel.setBackground(Color.BLACK);
		buttonPanel.setLayout(new GridLayout(0,1,0,10));
		
		topPanel = new JPanel();
		topPanel.setBackground(Color.BLACK);
		topPanel.setLayout(new BorderLayout());
		
		tabbedPane = new JTabbedPane();
		
		upgradesPanel = new ProgramUpgradesPanel(state);
		
		settingsPanel = new JPanel();
		settingsPanel.setBackground(Color.BLACK);
		settingsPanel.setLayout(new GridLayout(0,1,0,10));
		settingsPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
		
		startupPanel = new JPanel();
		startupPanel.setBackground(Color.BLACK);
		startupPanel.setLayout(new GridLayout(0,1,0,10));
		startupPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
		
		prestigeButtonsPanel = new JPanel();
		prestigeButtonsPanel.setBackground(Color.BLACK);
		prestigeButtonsPanel.setLayout(new GridLayout(0,1,0,10));

		
		//make Labels
		linesLabel = new JLabel("Lines of code: 0");
		linesLabel.setForeground(Color.WHITE);
				
		perSecondLabel = new JLabel("Lines per second: " + state.getLinesPerSecond());
		perSecondLabel.setForeground(Color.WHITE);
		
		devsLabel = new JLabel("Junior Developers: " + state.getNumJuniorDevs());
		devsLabel.setForeground(Color.WHITE);
		
		modifierLabel = new JLabel("Each Junior Developer producing " + state.getDevsMultiplier() +" lines per second.");
		modifierLabel.setForeground(Color.WHITE);
		

		
		//make buttons
		
		//button for hiring Junior Developers
		hireJuniorDevButton = new JButton("Hire a Junior Developer: " + state.getDevPrice());
		styleButton(hireJuniorDevButton);
				
		hireJuniorDevButton.addActionListener(e -> {
			state.hireDev();
			updateLabels();
		});
		
		//button for creating a program (prestige)
		createProgramButton = new JButton("Create program: " + state.getCreateProgramPrice() + " lines");
		styleButton(createProgramButton);
		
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
					"Program points can be spent on permanant upgrades.\n",
					"Create Program?",
					JOptionPane.YES_NO_OPTION
					);
			if (choice == JOptionPane.YES_OPTION) {
				state.createProgram();
				updateLabels();
			}
		});
		
		
		

		//button for new save
		newSaveButton = new JButton("Create New Save");
		styleButton(newSaveButton);
		
		newSaveButton.addActionListener(e -> {
			state.newSave();
			updateLabels();
		});
		
		
		
		
		//button for 2nd prestige "Launch Startup"
		launchStartupButton = new JButton( "<html><div style='text-align: center;'>"
			    + "Launch Startup<br>"
			    + "Requires 15 total programs created<br>"
			    + "Programs created: " + state.getLifetimeProgramPoints() + "/" + state.getLaunchStartupPrice()
			    + "</div></html>");
		styleButton(launchStartupButton);
		
		launchStartupButton.addActionListener(e -> {
			if (state.getLifetimeProgramPoints() >= state.getLaunchStartupPrice()) {
				state.launchStartup();
				updateLabels();
			}
		});
	
		//add everything to panel
		statsPanel.add(linesLabel);
		statsPanel.add(perSecondLabel);
		statsPanel.add(devsLabel);
		statsPanel.add(modifierLabel);
		
		buttonPanel.add(hireJuniorDevButton);
		
		mainPanel.add(buttonPanel, BorderLayout.SOUTH);
		mainPanel.add(topPanel, BorderLayout.NORTH);
		
		prestigeButtonsPanel.add(createProgramButton);
		prestigeButtonsPanel.add(launchStartupButton);
		
		topPanel.add(statsPanel, BorderLayout.WEST);
		topPanel.add(prestigeButtonsPanel, BorderLayout.EAST);
		
		
		
		settingsPanel.add(newSaveButton);
		
		//add panels to window
		tabbedPane.addTab("Main",  mainPanel);
		tabbedPane.addTab("Program Upgrades", upgradesPanel);
		tabbedPane.addTab("Startup Upgrades", startupPanel);
		tabbedPane.addTab("Settings", settingsPanel);
		
		//add tabs to window
		add(tabbedPane, BorderLayout.CENTER);
		
		//set starting label text
		updateLabels();
		
		//make timer
		gameTimer = new Timer(100, e -> {
			state.tick();
			updateLabels();
		});
				
		gameTimer.start();
		
		setVisible(true);	
	}
	
	private void updateLabels() {
		boolean canLaunchStartup = state.getLifetimeProgramPoints() >= state.getLaunchStartupPrice();
		String launchStartupColor = canLaunchStartup ? "white" : "#A9A9A9";
		
		linesLabel.setText(String.format("Lines of code: %.1f", state.getLines()));
		perSecondLabel.setText("Lines per second: " + state.getLinesPerSecond());
		devsLabel.setText("Junior Developers: " + state.getNumJuniorDevs());
		modifierLabel.setText("Each Junior Developer producing " + state.getDevsMultiplier() +" lines per second.");
		
		hireJuniorDevButton.setText(String.format("Hire Junior Dev: %.1f", state.getDevPrice()) + " lines");
		hireJuniorDevButton.setEnabled(state.getLines() >= state.getDevPrice());
		
		createProgramButton.setText(String.format("Create program: %.1f", state.getCreateProgramPrice()) + " lines.");
		createProgramButton.setEnabled(state.getLines() >= state.getCreateProgramPrice());
		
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
		
		upgradesPanel.updateLabels();
		}	
		
	private void styleButton(JButton button) {
		button.setForeground(Color.WHITE);
		button.setBackground(Color.DARK_GRAY);
		button.setFocusPainted(false);
		button.setRolloverEnabled(false);
	}
}
