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
import java.awt.GridBagLayout;
import java.awt.Dimension;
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
	private JLabel agentsLabel;
	private JButton buyAgentButton;
	private Timer gameTimer;
	private JButton createProgramButton;
	private JPanel topPanel;
	private JTabbedPane tabbedPane;
	private JPanel upgradesPanel;
	private JLabel upgradesLabel;
	private JButton buyBetterPromptsButton;

	
	
	public GameWindow() {
		state.loadGame();
		//Make the window
		setTitle("Idle Vibe Coder");
		setSize(400, 250);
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
		
		upgradesPanel = new JPanel();
		upgradesPanel.setBackground(Color.BLACK);
		upgradesPanel.setLayout(new GridLayout(0, 1, 0, 10));
		upgradesPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
		
		
		//make Labels
		linesLabel = new JLabel("Lines of code: 0");
		linesLabel.setForeground(Color.WHITE);
				
		perSecondLabel = new JLabel("Lines per second: " + state.getLinesPerSecond());
		perSecondLabel.setForeground(Color.WHITE);
		
		agentsLabel = new JLabel("AI Agents: " + state.getNumAgents());
		agentsLabel.setForeground(Color.WHITE);
		

		
		//make buttons
		
		//button for buying agents
		buyAgentButton = new JButton("Buy AI Agent: " + state.getAgentPrice());
		buyAgentButton.setForeground(Color.WHITE);
		buyAgentButton.setBackground(Color.DARK_GRAY);
		buyAgentButton.setFocusPainted(false);
		buyAgentButton.setRolloverEnabled(false);
				
		buyAgentButton.addActionListener(e -> {
			state.buyAgent();
			updateLabels();
		});
		
		//button for creating a program (prestige)
		createProgramButton = new JButton("Create program: " + state.getCreateProgramPrice());
		createProgramButton.setForeground(Color.WHITE);
		createProgramButton.setBackground(Color.DARK_GRAY);
		createProgramButton.setFocusPainted(false);
		createProgramButton.setRolloverEnabled(false);
		
		createProgramButton.addActionListener(e -> {
			if (!state.canCreateProgram()) {
				return;
			}
			
			int pointsGained = state.calculateProgramPoints();
			
			int choice = JOptionPane.showConfirmDialog(
					this,
					"Are you sure you want to create a program\n\n" +
					"This will reset your current progress.\n" +
					"You will gain " + pointsGained + " program points.\n" +
					"Program points can be spent on permenant upgrades.\n",
					"Create Program?",
					JOptionPane.YES_NO_OPTION
					);
			if (choice == JOptionPane.YES_OPTION) {
				state.createProgram();
				updateLabels();
			}
		});
		
		//button for buying better prompts
		buyBetterPromptsButton = new JButton( "<html>" +
			    "<b>Better AI Prompts</b><br>" +
			    "AI Agents produce an extra 0.25 lines of code per level.<br>" +
			    "Level: " + state.getBetterPromptsLevel() + "<br>" +
			    "Cost: " + String.format("%.0f", state.getBetterPromptsPrice()) + " Program Points" +
			    "</html>");
		buyBetterPromptsButton.setForeground(Color.WHITE);
		buyBetterPromptsButton.setBackground(Color.DARK_GRAY);
		buyBetterPromptsButton.setFocusPainted(false);
		buyBetterPromptsButton.setRolloverEnabled(false);
		
		buyBetterPromptsButton.addActionListener(e -> {
			if (!state.canBuyBetterPrompts()) {
				return;
			}
			state.buyBetterPrompts();
			updateLabels();
		});
		
		//add everything to panel
		statsPanel.add(linesLabel);
		statsPanel.add(perSecondLabel);
		statsPanel.add(agentsLabel);
		
		buttonPanel.add(buyAgentButton);
		
		mainPanel.add(buttonPanel, BorderLayout.SOUTH);
		mainPanel.add(topPanel, BorderLayout.NORTH);
		
		topPanel.add(statsPanel, BorderLayout.WEST);
		topPanel.add(createProgramButton, BorderLayout.EAST);
		
		upgradesPanel.add(buyBetterPromptsButton);
		
		//add panels to window
		tabbedPane.addTab("main",  mainPanel);
		tabbedPane.addTab("Upgrades", upgradesPanel);
		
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
		linesLabel.setText(String.format("Lines of code: %.1f", state.getLines()));
		perSecondLabel.setText("Lines per second: " + state.getLinesPerSecond());
		agentsLabel.setText("AI Agents: " + state.getNumAgents());
		
		buyAgentButton.setText(String.format("Buy AI Agent: %.1f", state.getAgentPrice()));
		buyAgentButton.setEnabled(state.getLines() >= state.getAgentPrice());
		
		createProgramButton.setText(String.format("Create program: %.1f", state.getCreateProgramPrice()));
		createProgramButton.setEnabled(state.getLines() >= state.getCreateProgramPrice());
		
		buyBetterPromptsButton.setText(String.format("<html>" +
			    "<b>Better AI Prompts</b><br>" +
			    "AI Agents produce an extra 0.25 lines of code per level.<br>" +
			    "Level: " + state.getBetterPromptsLevel() + "<br>" +
			    "Cost: " + String.format("%.0f", state.getBetterPromptsPrice()) + " Program Points" +
			    "</html>"));
		buyBetterPromptsButton.setEnabled(state.getProgramPoints() >= state.getBetterPromptsPrice());
	}	
}
