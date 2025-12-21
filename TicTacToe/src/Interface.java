import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

public class Interface extends JPanel implements ActionListener{

	//attributes
	//New image icons
	private ImageIcon Bomb2D = new ImageIcon("Bomb2D.jpg");
	private ImageIcon plane2D = new ImageIcon("2d plane.jpg");
	private ImageIcon blind2D = new ImageIcon("2DBlind.jpg");

	//New JButtons
	private JButton resetButton = new JButton("Reset");
	private JButton startButton = new JButton("START");
	private JButton upButton = new JButton("Increase Game Width");
	private JButton downButton = new JButton("Decrease Game Width");
	private JButton XplaneButton = new JButton("X_planeButton");
	private JButton OplaneButton = new JButton("O_planeButton");
	private JButton XblindButton = new JButton("X_blindButton");
	private JButton OblindButton = new JButton("O_blindButton");

	//Miscellaneous
	private int gameSize = 4;
	private Font agency = new Font("Ariel", Font.PLAIN, 60);

	//New Panels
	private GamePanel myGamePanel = new GamePanel(gameSize);
	private JPanel introPanel = new JPanel();
	private JPanel northPanel = new JPanel();
	private JPanel southPanel = new JPanel();

	//New JPanels
	private JLabel myTurnLabel = new JLabel();
	private JLabel displaygameSize = new JLabel("Game Size = "+gameSize);

	




	//Constructor
	public Interface() {
		myGamePanel.addNewActionListener(this);

		//Edit buttons
		resetButton.addActionListener(this);
		startButton.addActionListener(this);
		upButton.addActionListener(this);
		downButton.addActionListener(this);
		resetButton.setBackground(Color.WHITE);
		resetButton.setFocusable(false);
		startButton.setFocusable(false);
		XplaneButton.addActionListener(this);
		XplaneButton.setBackground(Color.WHITE);
		XplaneButton.setFocusable(false);
		OplaneButton.addActionListener(this);
		OplaneButton.setBackground(Color.WHITE);
		OplaneButton.setFocusable(false);
		XblindButton.addActionListener(this);
		XblindButton.setBackground(Color.WHITE);
		XblindButton.setFocusable(false);
		OblindButton.addActionListener(this);
		OblindButton.setBackground(Color.WHITE);
		OblindButton.setFocusable(false);






		//Add to visible Interface
		this.setLayout(new BorderLayout());
		this.add(introPanel, BorderLayout.CENTER);
		this.add(northPanel, BorderLayout.NORTH);
		this.add(southPanel, BorderLayout.SOUTH);


		myTurnLabel.setText("Turn: "+ myGamePanel.getTurn());
		displaygameSize.setHorizontalAlignment(JLabel.CENTER);
		displaygameSize.setFont(agency);


		//Edit Panels
		northPanel.setLayout(new GridLayout(2,1));
		northPanel.add(myTurnLabel);
		northPanel.add(resetButton);
		introPanel.setLayout(new BorderLayout());
		introPanel.add(startButton, BorderLayout.NORTH);
		introPanel.add(upButton, BorderLayout.EAST);
		introPanel.add(downButton, BorderLayout.WEST);
		introPanel.add(displaygameSize, BorderLayout.CENTER);
		southPanel.setLayout(new GridLayout(1,4));
		southPanel.add(XplaneButton);
		southPanel.add(OplaneButton);
		southPanel.add(XblindButton);
		southPanel.add(OblindButton);



	}

	//Resets the whole game and bring back intro screen
	public void resetMethod() {
		myGamePanel.reset();
		myGamePanel.reset();
		this.remove(myGamePanel);
		this.add(introPanel, BorderLayout.CENTER);
		XblindButton.setEnabled(true);
		OblindButton.setEnabled(true);
		XplaneButton.setEnabled(true);
		OplaneButton.setEnabled(true);
		this.revalidate();
		this.repaint();

	}

	//Displays current turn and disables blind buttons
	public void changeTurn() {
		myTurnLabel.setText("Turn: "+ myGamePanel.getTurn() );

		if (myGamePanel.getTurn() == 'X' && myGamePanel.returnXpressesBlind() == true) {
			XblindButton.setEnabled(false);

		}

		else if ((myGamePanel.getTurn() == '0' && myGamePanel.returnOpressesBlind() == true)){
			OblindButton.setEnabled(false);

		}




	}

	//Switch screens to game panel
	public void startGame() {
		this.remove(introPanel);
		this.add(myGamePanel, BorderLayout.CENTER);
		myGamePanel.addNewActionListener(this);
		this.revalidate();
		this.repaint();




	}

	//Increase the width of the tile board
	public void increseSize() {

		gameSize = gameSize +1;
		displaygameSize.setText("Game Size = " + gameSize);
		myGamePanel = new GamePanel(gameSize);



	}

	//Decrease the width of the tile board
	public void decreaseSize() {
		if (gameSize > 4) {
			gameSize = gameSize -1;
			displaygameSize.setText("Game Size = " + gameSize);
			myGamePanel = new GamePanel(gameSize);

		}
	}

	//Calls XpressesBlind function from game panel if the current turn matches the button pressed and they haven't pressed it before
	public void XblindFunction() {


		if (myGamePanel.getTurn() == 'X' && myGamePanel.returnXpressesBlind() == false) {
			myGamePanel.XpressesBlind();
		}

	}

	//Calls OpressesBlind function from game panel if the current turn matches the button pressed and they haven't pressed it before
	public void OblindFunction() {
		if (myGamePanel.getTurn() == '0' && myGamePanel.returnOpressesBlind() == false) {
			myGamePanel.OpressesBlind();
		}
	}








	public void actionPerformed(ActionEvent alan) {
		Object source = alan.getSource();

		if(source == resetButton) {
			resetMethod();
		}

		if(source == startButton) {
			startGame();

		}

		if(source == upButton) {
			increseSize();
		}

		if(source == downButton) {
			decreaseSize();
		}

		if(source== XblindButton) {
			XblindFunction();
		}

		if(source== OblindButton) {
			OblindFunction();
		}

		if (source == XplaneButton && myGamePanel.getTurn() == 'X') {
			myGamePanel.setXPlane();
			XplaneButton.setEnabled(false);
		}

		if (source == OplaneButton  && myGamePanel.getTurn() == '0') {
			myGamePanel.setOPlane();
			OplaneButton.setEnabled(false);
		}


		if (source == alan.getSource()) {
			changeTurn();
		}





	}


















}
