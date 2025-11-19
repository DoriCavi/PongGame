package ppPackage;
import static ppPackage.ppSimParams.*;

import java.awt.Color;
import java.awt.Container;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JTextField;
import javax.swing.JToggleButton;

import acm.graphics.GObject;
import acm.graphics.GOval;
/**skeleton code provided 
@author ferrie
public
 */
public class ppBall extends Thread {
// Instance variables
	double Yo, Y, X, Xo;
	public boolean hasEnergy;
	private double Xinit; // Initial position of ball - X
	private double Yinit; // Initial position of ball - Y
	private double Vo; // Initial velocity (Magnitude)
	private double theta; // Initial direction
	private double loss; // Energy loss on collision
	private Color color; // Color of ball
	private ppTable myTable; // Instance of ping-pong table
	GOval myBall; // Graphics object representing ball
	private boolean traceOn; 
//	private boolean Pause; 
	ppPaddle Paddle;
	ppPaddleAgent theAgent;
	JTextField Agent;
	JTextField Human;
	ScoreBoard AgentScore;
	ScoreBoard HumanScore;
		
//	GOval TP;                                 
//	GObject cur;
	
	
//	private Container allTracePoints; // ArrayList ?
	
	List<GOval> allTracePoints;
	/**
	* The constructor for the ppBall class copies parameters to instance variables, creates an
	* instance of a GOval to represent the ping-pong ball, and adds it to the display.
	*
	* @param Xinit - starting position of the ball X (meters)
	* @param Yinit - starting position of the ball Y (meters)
	* @param Vo - initial velocity (meters/second)
	* @param theta - initial angle to the horizontal (degrees)
	* @param color - ball color (Color)
	* @param loss - loss on collision ([0,1])
	* @param table - a reference to the ppTable class used to manage the display
	*/
public ppBall(double Xinit, double Yinit, double Vo, double theta, Color color, double loss, ppTable myTable, boolean traceOn, ScoreBoard AgentScore, ScoreBoard HumanScore) { 
	this.Xinit=Xinit; 
	this.Yinit=Yinit;
	this.Vo=Vo;
	this.theta=theta; 
	this.loss=loss;
	this.myTable = myTable;
	this.color = color;
	this.AgentScore = AgentScore;
	this.HumanScore = HumanScore;
	this.traceOn = traceOn;
	
	double ScrX = myTable.toScrX(Xinit-bSize); // Cartesian to screen
	double ScrY = myTable.toScrY(Yinit-bSize);
	myBall = new GOval(ScrX,ScrY,2*bSize*SCALE,2*bSize*SCALE);
	myBall.setColor(color);
	myBall.setFilled(true);
	
	myTable.getDisplay().add(myBall);



}

/** @return reference to myBall*/
public GObject  getBall() {
	 return myBall;
	
}

/**return the reference of Paddle object
 * 
 * @param myPaddle
 */
public void setPaddle(ppPaddle myPaddle) {
	Paddle = myPaddle;
}

/**return the reference of theAgent object
 * 
 * @param theAgent
 */
public void setAgent(ppPaddleAgent theAgent) {
	 this.theAgent = theAgent;
}

/** @return Y coordinate of the ball*/
public double getY() {
	return Y + Yo;
}


/** @return true if the ball is moving (has energy) and false otherwise */
public boolean ballInPlay() {  
	return hasEnergy;
}

//public void clear() {
//	for(int i = 0; i < allTracePoints.size(); i++) { 
//		allTracePoints.remove(allTracePoints.get(i));
//		 System.out.println("works");
		
//	}
//	for(ppBall cur : allTracePoints) {
//		remove(cur.getBall());
//	}
//	allTracePoints.clear();
//}


//entry point of the program

public void run() {
//	allTracePoints = new ArrayList<GOval>();
	
	
	// Initialize simulation parameters
	 double time = 0;                               // time (reset at each time)
	 double Vt = bMass*g/(4*Pi*bSize*bSize*k);      //Terminal velocity
	 double KEx = ETHR, KEy = ETHR;					//Kinetic energy in X and Y directions
	 double Vx; 									// X position and velocity variables
	 double Vy;										// Y position and velocity variables
	 Xo = Xinit; 									// Initial X offset (ball touching wall)	
	 Yo = Yinit;									// Initial Y offset
	 
	 
	 double Vox = Vo*Math.cos(theta*Pi/180); 		// x velocity component
	 double Voy = Vo*Math.sin(theta*Pi/180); 		// y velocity component
	 int Xscr;
	 int Yscr;
	 double PE = 0;
	 hasEnergy = true;
	 
	 
 //main simulation loop
 while (hasEnergy /*&& Pause*/ ) {     
	 
	 X = Vox*Vt/g*(1-Math.exp(-g*time/Vt));
	 Y = Vt/g*(Voy + Vt)*(1-Math.exp(-g*time/Vt)) - Vt*time;
	 Vx = Vox*Math.exp(-g*time/Vt);
	 Vy = (Voy+Vt)*Math.exp(-g*time/Vt) -Vt;
	 time += TICK;
	 
	 
	// Collision with ground
	 
	 
	 if (Vy < 0 && (Yo + Y) <=bSize ) {          
		 KEx = 0.5*bMass*Vx*Vx*(1-loss);  	 // Kinetic energy in X direction after collision
		 KEy = 0.5*bMass*Vy*Vy*(1-loss);	 // Kinetic energy in Y direction after collision
		 PE = 0;							 // Potential energy
		 Vox = Math.sqrt(2*KEx/bMass);		// Resulting horizontal velocity
		 if (Vx < 0) Vox = -Vox;			// Preserve sign of Voy
				
		 Voy = Math.sqrt(2*KEy/bMass);		// Resulting vertical velocity
		 time = 0;							// Reset current interval time
		 Xo += X;
		 Yo = bSize;
		 X = 0;
		 Y = 0;
		 
		 }
	 
	 
	 
		 
	 
	// Collision with the Paddle.
	 
	 
	 if (Vx > 0 && (Xo + X) >= (Paddle.getX()-bSize-ppPaddleW/2) ) {    //if statement verifying that the ball is going to the right and that it is at or before the paddle X position
		 if( Paddle.contact(Xo + X, Yo + Y)){							// predicate method from ppPaddle class checking whether the ball touch the paddle
		
		 KEx = 0.5*bMass*Vx*Vx*(1-loss);    							// Kinetic energy in X direction after collision	 
		 KEy = 0.5*bMass*Vy*Vy*(1-loss);								// Kinetic energy in Y direction after collision
		 KEy = Math.min(KEy, c*ETHR);										// limit the values of KEy to ETHR multiplied by a constant
		 KEx = Math.min(KEx, c*ETHR);										// limit the values of KEx to ETHR multiplied by a constant
		 PE = bMass*g*Y;												// Potential energy
		 Vox = -Math.sqrt(2*KEx/bMass)*ppPaddleXgain ; 					// Add constant boost ppPaddleXgain to Vx 			
		 Voy = Math.sqrt(2*KEy/bMass)*ppPaddleYgain*Paddle.getSgnVy(); //*Paddle.getVy();   // Add constant boost ppPaddleYgain to Vy and the sign of the paddle (going up or down)			Paddle.getSgnVy()
		 time = 0;														// time is reset to 0 
		 Xo = Paddle.getX() - (bSize + ppPaddleW/2) ;					// Update X and Y offsets
		 Yo += Y; 														// Yo is set to the current Y position for the next parablic trajectory
		 X = 0;															// Reset X to zero for start of next interval
		 Y = 0;															// Reset Y to zero for start of next interval
	 }

// ball misses the paddle 
	 else {																// checks if the ball misses the paddle
		 if (Vx > 0 && (Xo + X) >= (Paddle.getX()+ bSize + ppPaddleW) ) {
					hasEnergy = false;									// hasEnergy is set to false
					System.out.println("Player Missed!");			    // notify the user that he missed the ball
					Agent_score++;                                      // increment the score of the Agent
					AgentScore.SetScore(Agent, Agent_score);			// update the score of the Agent on the screen
		 }
		}
	 }
	 
	 
	 
	
	 
	 
	// Collision with theAgent.


	 if (Vx < 0 && (Xo + X) <= (theAgent.getX()+ bSize + ppPaddleW/2) ) {    //if statement verifying that the ball is going to the left and that it is at or after the paddle X position
		 
		 if(theAgent.contact(Xo + X, Yo + Y)){							// predicate method inherited from ppPaddle class checking whether the ball touch theAgent
		
		 KEx = 0.5*bMass*Vx*Vx*(1-loss);    							// Kinetic energy in X direction after collision
		 KEy = 0.5*bMass*Vy*Vy*(1-loss);								// Kinetic energy in Y direction after collision
		 KEy = Math.min(KEy, c*ETHR);										// limit the values of KEy to ETHR multiplied by a constant
		 KEx = Math.min(KEx, c*ETHR);										// limit the values of KEx to ETHR multiplied by a constant
		 PE = bMass*g*Y;												 // Potential energy
		 Vox = Math.sqrt(2*KEx/bMass)*ppPaddleXgain; 					  // Add constant boost ppPaddleXgain to Vx		
		 
		 Voy = Math.sqrt(2*KEy/bMass)*ppPaddleYgain*theAgent.getSgnVy();  // Add constant boost ppPaddleYgain to Vy and the sign of theAgent (going up or down)			
		 time = 0;														  // time is reset to 0 
		 Xo = theAgent.getX()+ bSize  + ppPaddleW/2;				      // Update X and Y offsets
		 Yo += Y; 														 // Yo is set to the current Y position for the next parablic trajectory
		 X = 0;															 // Reset X to zero for start of next interval
		 Y = 0;															 // Reset Y to zero for start of next interval
	 }
	 
// checks if the ball misses the paddle 
	 else {				
		 if((Xo + X) <= (theAgent.getX()- bSize - ppPaddleW)) {
					hasEnergy = false;									// hasEnergy is set to false
					System.out.println("Agent Missed!");				// notify the user that the Agent missed the ball
					Human_score++;										// increment the score of the user/player
					HumanScore.SetScore(Human, Human_score);			// update the score of the player on the screen
		 }
		}
	 }
	 
// verify whether the ball hits out of bound
	 if(myBall.getY() <= 0) {
		 if(Vx < 0) {  												// if the paddle hit the ball last
			 hasEnergy = false;									    // hasEnergy is set to false
				System.out.println("Player Missed! Out of bound!");	// notify the user that he missed the ball
				Agent_score++;                                      // increment the score of the Agent
				AgentScore.SetScore(Agent, Agent_score);	
		 }
		 else if(Vx > 0) {											// if the Agent hit the ball last
			 hasEnergy = false;									    // hasEnergy is set to false
				System.out.println("Agent Missed! Out of bound!");	// notify the user that the Agent missed the ball
				Human_score++;										// increment the score of the user/player
				HumanScore.SetScore(Human, Human_score);			// update the score of the player on the screen
		 }
	 }
	 
	 
	 
	// Update ball position on screen
	 
	 Xscr = (int) myTable.toScrX(Xo + X - bSize);            			// Convert to X screen units
	 Yscr = (int) myTable.toScrY(Y + Yo + bSize);  			 			// Convert to Y screen units
	 
	 myBall.setLocation(Xscr,Yscr);            	            			//Set the ball to Xscr & Yscr	  
	 myTable.getDisplay().pause(TICK*ppSimPaddleAgent.getTickValue());  // Delay and update clocks , convert time units to mS

	 
	 if(traceOn) {  						 // add the trace point on the display if the JToggle button Trace is on 
	 myTable.trace(Xo+X,Yo+Y,Color.BLACK);	// method from ppTable class that create and adds trace point to the display
	 }
	 
	 
	 if( KEx + KEy + Math.abs(PE) < ETHR) hasEnergy = false;  // Terminate if insufficient energy
	 
	 
//	 if(true) 
//		 System.out.printf("t:%.2f X:%.2f Y:%.2f Vx: %.2f Vy: %.2f\n" ,time, Xo + X, Y+ Yo, Vx, Vy);   
 
}
}

}
 













