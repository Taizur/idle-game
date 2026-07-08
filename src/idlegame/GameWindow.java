package idlegame;

import javax.swing.JFrame;
import javax.swing.Timer;
import java.awt.BorderLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JTabbedPane;



public class GameWindow extends JFrame {
	
	private GameState state = new GameState();
	
	private MainPanel mainPanel;
	private Timer gameTimer;
	private JTabbedPane tabbedPane;
	private ProgramUpgradesPanel upgradesPanel;
	private SettingsPanel settingsPanel;
	private StartupUpgradesPanel startupPanel;
	
	
	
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
		tabbedPane = new JTabbedPane();
		
		mainPanel = new MainPanel(state);
		
		upgradesPanel = new ProgramUpgradesPanel(state);
		
		settingsPanel = new SettingsPanel(state, () -> tabbedPane.setSelectedIndex(0));
		
		startupPanel = new StartupUpgradesPanel(state);
		
		
		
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
		mainPanel.updateLabels();
		upgradesPanel.updateLabels();
		startupPanel.updateLabels();
		settingsPanel.updateLabels();
	}	
}
