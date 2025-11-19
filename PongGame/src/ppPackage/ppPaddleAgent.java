package ppPackage;
import static ppPackage.ppSimParams.*;

import java.awt.Color;

import acm.graphics.GRect;
/**skeleton code provided 
@author ferrie
public
 */

public class ppPaddleAgent extends ppPaddle {
	ppBall myBall;
	
	/**Create a paddle with the specified parameters 
	 * this constructor is inherited from the ppPaddle class
	 * 
	 * @param X      Paddle X location
	 * @param Y       Paddle Y location
	 * @param myColor  instance of Color
	 * @param myTable instance of ppTable
	 */
	public ppPaddleAgent(double X, double Y, Color myColor, ppTable myTable){
		super(X, Y, myColor, myTable);   // constructor inherited from ppPaddle class
}


	public void run() {
		int skip = 0;
		while(true) {
			Vx = (X - lastX)/TICK;                       // X velocity of the paddle
			Vy= (Y- lastY)/TICK;						// 	Y velocity of the paddle
			lastX  = X;
			lastY = Y;
			myTable.getDisplay().pause(TICK*TIMESCALE); // Time to mS
			
		if(ppSimPaddleAgent.getlagValue() == lag_default) {     // intial lag of theAgent object (0) 
			setY(myBall.getY());								//theAgent is displayed as usual if the condition is respected
		}
			else {
				if(skip++ >= ppSimPaddleAgent.getlagValue()) {      // condition to make theAgent lag 
					setY(myBall.getY());							// set the position of theAgent to the position of the ball 
					skip = 0;									   //reset the value of skip
				}
			}
			
		}
	}
	

/**
 * provide a reference to the ball
 * @return void
 * @param myBall
 */
	public void attachBall(ppBall myBall) {
		this.myBall = myBall;
		
	}
	
	
}
