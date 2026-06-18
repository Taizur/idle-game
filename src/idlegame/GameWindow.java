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
	
	
	public GameWindow() {
		//Make the window
		setTitle("Idle Vibe Coder");
		setSize(400, 250);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new BorderLayout());
		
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
		
		//make Labels
		linesLabel = new JLabel("Lines of code: 0");
		linesLabel.setForeground(Color.WHITE);
				
		perSecondLabel = new JLabel("Lines per second: " + state.getLinesPerSecond());
		perSecondLabel.setForeground(Color.WHITE);
		
		agentsLabel = new JLabel("AI Agents: " + state.getNumAgents());
		agentsLabel.setForeground(Color.WHITE);
		
		//make buttons
		buyAgentButton = new JButton("Buy AI Agent: " + state.getAgentPrice());
		buyAgentButton.setForeground(Color.WHITE);
		buyAgentButton.setBackground(Color.DARK_GRAY);
		buyAgentButton.setFocusPainted(false);
		buyAgentButton.setRolloverEnabled(false);
		
		buyAgentButton.addActionListener(e -> {
			state.buyAgent();
			updateLabels();
		});
		
		//add everything to panel
		statsPanel.add(linesLabel);
		statsPanel.add(perSecondLabel);
		statsPanel.add(agentsLabel);
		
		buttonPanel.add(buyAgentButton);
		
		mainPanel.add(statsPanel, BorderLayout.NORTH);
		mainPanel.add(buttonPanel, BorderLayout.SOUTH);
		
		
		//add panels to window
		add(mainPanel, BorderLayout.CENTER);
		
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
		
	}
	
	
}
