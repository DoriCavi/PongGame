package ppPackage;
import static ppPackage.ppSimParams.*;
import java.awt.Color;

import acm.graphics.GOval;
import acm.graphics.GRect;

@SuppressWarnings("serial")
/**skeleton code provided 
@author ferrie
public
 */
public class ppTable  extends ppSimPaddleAgent {
	// Instance Variables
	    ppSimPaddleAgent dispRef;	
		ppPaddleAgent theAgent; 	// instance of ppPaddleAgent
		ppBall myBall;     			// instance of ppBall
	    ppPaddle myPaddle; 			// instance of ppPaddle
		ppTable myTable; 			// instance of ppTable
		GRect Floor;  				// GRect implements floor 
		
	/**Draws a line of thickness scrHEIGHT down from the top and add it to the display
	 * 
	 * @param dispRef
	 */
		public ppTable(ppSimPaddleAgent dispRef)  {
	
		this.dispRef = dispRef;
		
		 Floor = new GRect( 0 , scrHEIGHT , scrWIDTH + OFFSET , 3 ); 
		 Floor.setColor(Color.BLACK);
		 Floor.setFilled(true);
		 dispRef.add(Floor);
		}
		
/**convert X coordinate to Screen X  coordinate
 * 
 * @param X  real X coordinate
 * @return   X screen coordinate
 */
		 double toScrX(double X) {   
			return X*SCALE;
			
		 }
		 
/**convert Y coordinate to Screen Y coordinate
 * 
 * @param Y      real Y coordinate
 * @return       Y screen coordinate
 */
		 double toScrY(double Y) {
			 return scrHEIGHT - Y*SCALE;
			 
		 }
		 
	    ppSimPaddleAgent getDisplay() { //  Reference  to  display 
			return dispRef;
			
		}
	    
/** convert Screen X  coordinate to X coordinate
 * 
 * @param ScrX   X screen coordinate
 * @return       real X coordinate
 */
		double ScrtoX (double ScrX) { 
			return  ScrX/SCALE;
			
		}
		
/**convert Screen Y  coordinate to Y coordinate
 * 
 * @param ScrY    Y screen coordinate
 * @return   real Y coordinate
 */
		double ScrtoY (double ScrY) { 
			return 	(scrHEIGHT - ScrY)/SCALE;
			
		}

/**plot  trace point on the display
 * 
 * @param x   X real coordinate 
 * @param y   Y real coordinate 
 * @param color  color parameter
 */
		void trace(double x, double y, Color color) {
			double ScrX = toScrX(x);                     // convert the X coordinate to screen X coordinate
			double ScrY =  toScrY(y);					 // convert the Y coordinate to screen Y coordinate
			GOval  pt  =  new  GOval(ScrX,ScrY,PD,PD);   // create an instance of GOval
			pt.setColor(color); 						// set the color of pt to black 
			pt.setFilled(true);
			dispRef.add(pt);							// add the trace point (pt) on the display
			}

		
/** newScreen @return void erases the screen and add a new ground plane*/
	void newScreen() {
		dispRef.removeAll(); // remove all the element on the screen
		dispRef.add(Floor); // add a new ground 

				
	}
}
	


