package Package;
import java.awt.Color;
import java.awt.Font;

import javax.swing.*;
import javax.swing.border.Border;

public class Tile extends JButton {

	//attributes
	private char mySymbol = ' ';
	private boolean clicked = false;
	
	//Constructor
	public Tile() {
		Border tileBorder = BorderFactory.createLineBorder(Color.BLACK);
		Font agency = new Font("Algerian", Font.PLAIN, 25);
		this.setFocusable(false);
		this.setBackground(Color.WHITE);
		this.setBorder(tileBorder);
		this.setFont(agency);
	}
	
	
	//Sets the text to white
	public void blindTile() {
		this.setForeground(Color.WHITE);
	}
	
	//Sets the text to black
	public void blackTile() {
		this.setForeground(Color.BLACK);
	}

	//Resets the tile
	public void clear() {
		this.setSymbol(' ');
		clicked = false;
		
	}

	
	//If the tile hasn't been clicked 'clicked' to be true and set the tile's symbol and text to 'c' which when passed will be the current turn
	public void setSymbol(char c){
		if (clicked == false) {
			this.mySymbol = c;
			this.setText(""+c);
			clicked = true;
		}		
	}

	//Returns the symbol of the tile
	public char getSymbol(){
		return this.mySymbol;
	}
	
	//Returns whether it has been clicked
	public boolean isClicked() {
		return clicked;
	}
	
	//Sets the boolean 'clicked'
	public void setClicked(boolean c) {
		clicked = c;
	}












}
