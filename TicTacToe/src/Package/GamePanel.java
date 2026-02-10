package Package;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class GamePanel extends  JPanel implements ActionListener{

	//attributes

	//Arrays
	private Tile[] myTiles = new Tile[' '];

	//Integers and chars
	private int gameWidth;
	private int count = 1;
	private int resetCheckCount = 0;
	private final char INVALID_TILE = '.';
	private char currentTurn = 'X';

	//Booleans
	private boolean southBlocked = false;
	private boolean southEastBlocked = false;
	private boolean southWestBlocked = false;
	private boolean eastBlocked = false;
	private boolean XisBlind = false;
	private boolean OisBlind = false;
	private boolean Xplane = false;
	private boolean Oplane = false;


	private ActionListener alan;



	//Constructor
	public GamePanel(int a) {
		myTiles = new Tile[a * a];
		this.setLayout(new GridLayout(a,a));
		gameWidth = a;
		for(int i=0; i< myTiles.length; i++) {
			myTiles[i] = new Tile();
			this.add(myTiles[i]);
			myTiles[i].addActionListener(this);

		}
	}

	//Sets the OisBlind boolean to true 
	public void XpressesBlind() {
		OisBlind = true;
	}

	//Sets the XisBlind boolean to true 
	public void OpressesBlind() {
		XisBlind = true;
	}

	//Returns XisBlind
	public boolean returnOpressesBlind() {
		return XisBlind;

	}

	//Returns OisBlind
	public boolean returnXpressesBlind() {
		return OisBlind;

	}


	//Makes text on the tiles visible/black
	public void blackFont() {
		for(int i=0; i< myTiles.length; i++) {
			myTiles[i].blackTile();
		}
	}

	//Returns the symbol of the tile to the east of the current tile
	private char getEast(int index) {

		//returns Invalid if tile is on the right border
		if ((index + 1) % gameWidth == 0) {
			return INVALID_TILE;
		}

		//Returns invalid if tile is blank
		else if (myTiles[index].getSymbol() == ' ') {
			return INVALID_TILE;
		}

		else
		{
			return myTiles[index + 1].getSymbol();
		}
	}

	//Returns the symbol of the tile to the south of the current tile
	private char getSouth(int index) {

		//Returns invalid if current tile is on the bottom row
		if (index >= (myTiles.length - gameWidth)){
			return INVALID_TILE;
		}

		//Returns invalid if tile is blank
		else if (myTiles[index].getSymbol() == ' ') {
			return INVALID_TILE;
		}

		else {
			return myTiles[index + gameWidth].getSymbol();
		}

	}

	//Returns the symbol of the tile to the south east of the current tile
	private char getSouthEast(int index) {

		//Returns invalid if tile is on the right border
		if ((index + 1) % gameWidth == 0) {
			return INVALID_TILE;
		}

		//Returns invalid if tile is on the bottom
		else if (index >= (myTiles.length - gameWidth)){
			return INVALID_TILE;
		}

		//Returns invalid if tile is blank
		else if (myTiles[index].getSymbol() == ' ') {
			return INVALID_TILE;
		}

		else {
			return myTiles[index + 1 + gameWidth].getSymbol();
		}
	}

	//Returns the symbol of the tile to the south west of the current tile
	private char getSouthWest(int index) {

		//Returns invalid if the tile is on the left border
		if (index  % gameWidth == 0) {
			return INVALID_TILE;
		}

		//Returns invalid if tile on the bottom
		else if (index >= (myTiles.length - gameWidth)){
			return INVALID_TILE;
		}

		//Returns invalid if tile is blank
		else if (myTiles[index].getSymbol() == ' ') {
			return INVALID_TILE;
		}

		else {
			return myTiles[index - 1 + gameWidth].getSymbol();
		}


	}


	//Compares all tiles connected to the current tile in the for loop or 'i'
	public void checkTiles(int i) {

		//Compares 'i' with the east tile and if they match run checkTiles again with 'i' now being the east tile, increment the count by one 
		if (myTiles[i].getSymbol() == getEast(i) && eastBlocked == false) {
			count = count + 1;
			checkTiles(i+1);					
		}

		//Compares 'i' with the east tile and if they don't match and if the count is < 4, block the east win route, reset checkTiles to the first tile checked in the previous if statement
		else if (myTiles[i].getSymbol() != getEast(i) && eastBlocked == false && count < 4){
			eastBlocked = true;
			checkCount();
			resetCheckCount = count -1 ;
			count = 1;
			if (resetCheckCount > 0) {
				checkTiles(i - resetCheckCount);
			}
		}


		//Compares 'i' with the south-east tile and if they match run checkTiles again with 'i' now being the south-east tile, increment the count by one
		if (myTiles[i].getSymbol() == getSouthEast(i) && southEastBlocked == false) {
			count = count + 1;
			checkTiles(i+1+gameWidth);
		}

		//Compares 'i' with the South East tile and if they don't match and if the count is < 4, block the southEast win route, reset checkTiles to the first tile checked in the previous if statement
		else if (myTiles[i].getSymbol() != getSouthEast(i) && southEastBlocked == false && count < 4){
			southEastBlocked = true;
			checkCount();
			resetCheckCount = count -1;
			count = 1;
			if (resetCheckCount > 0) {
				checkTiles(i - (resetCheckCount * (1+gameWidth)));
			}

		}


		//Compares 'i' with the south tile and if they match run checkTiles again with 'i' now being the south tile, increment the count by one 
		if (myTiles[i].getSymbol() == getSouth(i) && southBlocked == false) {
			count = count + 1;
			checkTiles(i+gameWidth);
		}

		//Compares 'i' with the south tile and if they don't match and if the count is < 4, block the east win route, reset checkTiles to the first tile checked in the previous if statement
		else if (myTiles[i].getSymbol() != getSouth(i) && southBlocked == false && count < 4){
			southBlocked = true;
			checkCount();
			resetCheckCount = count -1;
			count = 1;
			if (resetCheckCount > 0) {
				checkTiles(i - (resetCheckCount * gameWidth));

			}

		}


		//Compares 'i' with the south-west tile and if they match run checkTiles again with 'i' now being the south-west tile, increment the count by one 
		if (myTiles[i].getSymbol() == getSouthWest(i) && southWestBlocked == false) {
			count = count + 1;
			checkTiles(i-1+gameWidth);

		}

		//Compares 'i' with the southWest tile and if they don't match and if the count is < 4, block the southWest win route, reset checkTiles to the first tile checked in the previous if statement
		else if (myTiles[i].getSymbol() != getSouthWest(i) && southWestBlocked == false && count < 4){
			southWestBlocked = true;
			checkCount();
			resetCheckCount = count -1;
			count = 1;
			if (resetCheckCount > 0) {
				checkTiles(i - (resetCheckCount * ( -1 + gameWidth)));
			}

		}
		checkCount();

	}

	public void checkCount() {
		if (gameWidth == 3) {

			//When the count == 3 show the winner and disable all tiles
			if (count == 3) {
				if(currentTurn == 'X') {
					JOptionPane.showMessageDialog(this, "0 is the winner!");
					for(int p=0; p<myTiles.length; p++) {
						myTiles[p].setEnabled(false);
					}
				}

				else {
					JOptionPane.showMessageDialog(this, "X is the winner!");
					for(int p=0; p<myTiles.length; p++) {
						myTiles[p].setEnabled(false);
					}
				}

				count =1;
			}
		}
		else {

			//When the count == 4 show the winner and disable all tiles
			if (count == 4) {
				if(currentTurn == 'X') {
					JOptionPane.showMessageDialog(this, "0 is the winner!");
					for(int p=0; p<myTiles.length; p++) {
						myTiles[p].setEnabled(false);
					}
				}

				else {
					JOptionPane.showMessageDialog(this, "X is the winner!");
					for(int p=0; p<myTiles.length; p++) {
						myTiles[p].setEnabled(false);
					}
				}

				count =1;
			}
		}
	}


	//for loop that runs checkTile for every tile in the array from 0-end and when one tile is done being checked re-open all win routes and reset the count to 1
	public void checkWinner() {
		for(int i=0; i<myTiles.length; i++) {	
			southBlocked = false;
			southEastBlocked = false;
			eastBlocked = false;
			southWestBlocked = false;
			count =1;
			checkTiles(i);
		}
	}



	//Turns all tiles enable and blank. Turns all booleans false
	public void reset() {

		for(int i=0; i<myTiles.length; i++) {
			myTiles[i].setEnabled(true);
			myTiles[i].clear();
		}
		XisBlind = false;
		OisBlind = false;
		Xplane = false;
		Oplane = false;
	}

	//Returns current turn
	public char getTurn() {
		return currentTurn;
	}

	//Switches the current turn to the opposite of the current turn
	public void switchTurn(){
		if (currentTurn == '0') {
			currentTurn = 'X';

		}
		else {
			currentTurn = '0';
		}

		alan.actionPerformed(new ActionEvent(this, 101, "Change turn"));

	}





	//Passes the boolean "isClicked" for the tile clicked
	public void tileClicked(Tile t) {

		if (t.isClicked() == false) {
			t.setSymbol(currentTurn);
			this.switchTurn();

			//Changes the font of the symbols to white if the current turn is blind
			if ( currentTurn == '0' && OisBlind == true) {
				for(int i=0; i< myTiles.length; i++) {
					myTiles[i].blindTile();
				}
			}

			else if (currentTurn == 'X' && XisBlind == true) {
				for(int i=0; i< myTiles.length; i++) {
					myTiles[i].blindTile();
				}
			}

			//Changes the font to black if the current turn is not blind 
			else {
				for(int i=0; i< myTiles.length; i++) {
					myTiles[i].blackTile();
				}
				//So the player is only blind for one turn
				XisBlind = false;
				OisBlind = false;
			}
		}

	}

	public void setXPlane() {
		Xplane = true;
	}

	public void setOPlane() {
		Oplane = true;
	}

	//Resets the symbols on the tiles of one row if the buttons are pressed
	public void planeFunction(int t) {
		if (Xplane == true || Oplane == true) {
			for(int i=t; i< t+gameWidth; i++) {
				myTiles[i].clear();
				myTiles[i].setText("");

			}
			Oplane = false;
			Xplane = false;
		}
	}



	public void addNewActionListener (ActionListener a) {
		alan = a;
	}

	//Triggers every time a tile is clicked
	public void actionPerformed(ActionEvent e) {
		Tile clicked =(Tile)e.getSource();
		int index = -1;

		//Assigns the index the value of the tile clicked in the tile array
		for(int i=0; i<myTiles.length; i++) {
			if(myTiles[i] == clicked) {
				index = i;
			}
		}

		//If the plane boolean is true call the plane function when the tile is clicked 
		if(Xplane == true || Oplane == true) {
			planeFunction(index);
		}
		else {
			tileClicked(clicked);
		}

		checkWinner();

	}

}
