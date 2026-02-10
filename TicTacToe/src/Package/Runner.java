package Package;
import javax.swing.JFrame;

public class Runner {
	public static void main(String[] args) {
		JFrame window = new JFrame();
		window.setSize(800,800);
		window.setTitle("Tic-Tac-Toe");
		window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		window.setContentPane(new Interface());
		window.setVisible(true);
		
	}
	
	
}
