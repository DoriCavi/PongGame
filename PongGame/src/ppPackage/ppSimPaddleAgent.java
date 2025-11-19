package ppPackage;

import static ppPackage.ppSimParams.*;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.MouseEvent;


import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JSlider;
import javax.swing.JTextField;
import javax.swing.JToggleButton;
import acm.program.GraphicsProgram;
import acm.util.RandomGenerator;

@SuppressWarnings("serial")
/**skeleton code provided 
@author ferrie
public
 */
public class ppSimPaddleAgent extends GraphicsProgram {
	
//	List<ppBall> allTracePoints;


	public static void main(String[] args) {
		new ppSimPaddleAgent().start(args);
	}
	
 /*Instance variables of ppSimPaddleAgent class */
	
	private ppTable myTable;
	private ppPaddle myPaddle;
	private ppPaddleAgent theAgent;
	private ppBall myBall;
	JToggleButton Trace;
	RandomGenerator rgen;
	private static JSlider Slider; 
	private static JSlider lag; 
	JTextField Agent;
	JTextField Human;
	ScoreBoard AgentScore;  //instance variable of ScoreBoard class
	ScoreBoard HumanScore;  //instance variable of ScoreBoard class
//	private JToggleButton Pause;
	
	

	public void init() {
		this.resize(scrWIDTH + OFFSET, scrHEIGHT + OFFSET);    //initialize window size 
		
//		allTracePoints = new ArrayList<ppBall>();
		
		//The following buttons are added to the bottom of the display
		
		add(new JButton("Clear"), SOUTH);
		add(new JButton("New Serve"), SOUTH);

		Trace = new JToggleButton("Trace", true);			//enable the trace to be displayed when toggled
		add((Trace), SOUTH);

		add(new JButton("Quit"), SOUTH);  					// this button quit the game when pressed
		add(new JButton("Cheat"), SOUTH);

//		Pause= new JToggleButton("Pause", false);			//enable the trace to be displayed when toggled
//		add((Pause), SOUTH);
//		
		
// Slider slow down the game play when slid from the left to the right
		Slider = new JSlider( Slider_min ,Slider_max ,(int) TIMESCALE);  
		add(new JLabel("+t"), SOUTH);
		add(Slider, SOUTH);
		add(new JLabel("-t"), SOUTH);
		
		
// Slider slow down the paddle when slid from the left to the right
		lag = new JSlider( lag_default, lag_max , lag_default);  
		add(new JLabel("-lag"), SOUTH);
		add(lag, SOUTH);
		add(new JLabel("+lag"), SOUTH);
		
		
	
		
// instances of ScoreBoard class are created
		add(new JLabel("Agent"), NORTH);  
		AgentScore = new ScoreBoard(Agent, this);   // instance of ScoreBoard class is created, this refer to the current program instance

		add(new JLabel("Human"), NORTH); 
		HumanScore = new ScoreBoard(Human, this);


//	random number generator
		rgen = RandomGenerator.getInstance();
		rgen.setSeed(RSEED);

		myTable = new ppTable(this);           //Instantiate the display
		myBall = newBall();    				   

//	Initialization of the 2 paddles

		myPaddle = new ppPaddle(ppPaddleXinit, ppPaddleYinit, ColorPaddle, myTable);      //  create paddle 
		theAgent = new ppPaddleAgent(ppAgentXinit, ppAgentYinit, ColorAgent, myTable);    // create theAgent, another paddle 

//	…inform ball of paddle and agents…

		myBall.setPaddle(myPaddle);  //return the reference of Paddle object
		myBall.setAgent(theAgent);   //return the reference of theAgent object
		theAgent.attachBall(myBall);  //set instance variable in ppPaddleAgent

		addActionListeners();	// enables the implementation of interactive button on the display
		addMouseListeners();   // enables mouse-event reporting

		add(myBall.getBall()); // Each thread must be explicitly started
		theAgent.start();      // start the init method of ppPaddleAgent class
		myPaddle.start();	   // start the run method of ppPaddle class
		myBall.start();        // start the ppBall class main program

	}

	public void mouseMoved(MouseEvent e) {
		myPaddle.setY(myTable.ScrtoY((double) e.getY()));  // The Y location of myPaddle is set to the Y coordinate of the mouse
	}
	
/** @return current value of the Slider*/
	public static double getTickValue() {
		return  (double) Slider.getValue();  
	}
	
/** @return current value of the lag slider*/
public static double getlagValue() {
	return  (double) lag.getValue();  
}
	
/**create a new instance of the ppBall class with random parameters 
 * 
 * @return  instance of ppBall
 */
	ppBall newBall() {
		
		double iYinit = rgen.nextDouble(YinitMIN,YinitMAX);					// Current Yinit
		double iLoss = rgen.nextDouble(EMIN,EMAX);							// Current loss coefficient 
		double  iTheta  =  rgen.nextDouble(ThetaMIN,ThetaMAX);				//  Current  launch  angle
		double iVel = rgen.nextDouble(VoMIN,VoMAX);							// Current velocity
		Color iColor = Color.RED;											 //Color is set to RED

		myBall = new ppBall(XINIT, iYinit, iVel, iTheta, iColor, iLoss, myTable, Trace.isSelected(), AgentScore, HumanScore );  // create a new instance of myBall 
		return myBall;																											//return that instance when the method is called
	}

//	
	public void actionPerformed(ActionEvent e) {
		String command = e.getActionCommand();
			
			if (command.equals("Clear") && !(myBall.ballInPlay())) { 				//  clear scores 
				AgentScore.SetScore(Agent, 0);          // set the Agent score on the screen to 0
				Agent_score -= Agent_score;  			// Set the Agent Score to 0
				HumanScore.SetScore(Human, 0);			// set the Human score on the screen to 0
				Human_score -= Human_score; 			// Set the Human Score to 0
				
				lag.setValue(lag_default);    					//set the value of the slider to its initial position 
				Slider.setValue((int) TIMESCALE);       //set the value of the slider to its initial position 
			

		}
			
// set the score of the opponent to zero
			if (command.equals("Cheat")) {
				AgentScore.SetScore(Agent, 0);          // set the Agent score on the screen to 0
				Agent_score -= Agent_score;  			// Set the Agent Score to 0
			}
			
			if (command.equals("Pause")) {
				
			}
		
/*set  a new game when the button is pressed*/
		else if (command.equals("New Serve")) {  
			if (myBall.ballInPlay()); // condition that ensure the ball is not moving before starting a new game
			else {
				
				myTable.newScreen();  //clear the display and add a new ground
				
				lag.setValue(lag_default);    					//set the value of the slider to its initial position 
				Slider.setValue((int) TIMESCALE);       //set the value of the slider to its initial position
				
				myBall = newBall();   // create an instance of ppBall
				
				myBall.setPaddle(myPaddle);   //return the reference of Paddle object
				myBall.setAgent(theAgent);    //return the reference of theAgent object
				theAgent.attachBall(myBall);  //set instance variable in ppPaddleAgent
				
				addActionListeners();	// enables the implementation of interactive button on the display
				addMouseListeners();   // enables mouse-event reporting

				add(myBall.getBall());     // add myBall object to the display
				add(myPaddle.getPaddle()); // add myPaddle to the display using the getPaddle method
				add(theAgent.getPaddle());  // add theAgent to the display using the getPaddle  inherited method 
				myBall.start();             // start the ppBall class main program
				
				
//				for(int i = 0; i < List.size(); i++) { // in ppBall
//				}
//				for(ppBall curBall: allBalls) {
//					remove(curBall.getBall());  // remove from the screen
//				}
//				allBalls.clear()  // delete from the list 
	
			}
		}
			//The game is quit when this button is pressed
			else if (command.equals("Quit")) {
			System.exit(0);
		}

	}

}
