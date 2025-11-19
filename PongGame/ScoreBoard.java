package ppPackage;

import javax.swing.JTextField;

@SuppressWarnings("serial")


public class ScoreBoard extends ppSimPaddleAgent  {
	//instance variables
	ppSimPaddleAgent dispRef;
	JTextField Agent_Score;
	
/**display a text field at the top of the screen of length 5 
 * and set its value to 0 by default
 * 
 * @param Agent_Score text field that is displayed on the screen
 * @param dispRef  reference to the ppSimPaddleAgent
 */
public ScoreBoard(JTextField Agent_Score, ppSimPaddleAgent dispRef ) { 
		this.dispRef = dispRef;           // referencing the instance variable to the  parameter 
		Agent_Score = new JTextField(5);  // the size of the text field is set to 5
		this.Agent_Score = Agent_Score;   // referencing the instance variable to the  parameter 
		dispRef.add(Agent_Score, NORTH);  //  the text field is placed at the top of the display
		Agent_Score.setText("     0");         // text value set to  0
		

	
	}
/**set the value of the text field to the integer entered
 * 
 * @param Agent_Score  TextField initialized at the constructor 
 * @param a   the value in the text field is set to a
 */
	public void SetScore(JTextField Agent_Score, int a) {
		Agent_Score =  this.Agent_Score;            // referencing the parameter to the  instance variable  
		Agent_Score.setText(Integer.toString(a));  // set the value of the text field to the input
	}

}
