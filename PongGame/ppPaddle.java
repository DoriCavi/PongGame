package ppPackage;
import static ppPackage.ppSimParams.*;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

import acm.graphics.GObject;
import acm.graphics.GRect;
/**skeleton code provided 
@author ferrie
public
 */

public class ppPaddle extends Thread {
	double X; // Paddle X location
	double Y; // Paddle Y location
	double Vx; // Paddle velocity in X
	double Vy; // Paddle velocity in Y
	double lastX; // X position on previous cycle
	double lastY; // Y position on previous cycle
	ppTable myTable; // Instance of pp table.
	GRect Paddle; // GRect implements paddle
	Color myColor;
	
/**Create a paddle with the specified parameters 
 * 	
 * @param X        Paddle X location
 * @param Y        Paddle Y location
 * @param myColor  
 * @param myTable  instance of ppTable
 */
	public ppPaddle(double X, double Y, Color myColor, ppTable myTable){
		this.X = X;
		this.Y = Y;
		this.myTable = myTable;
		lastX = X;
		lastY= Y;
		this.myColor = myColor;
		 double ScrX = myTable.toScrX(X-ppPaddleW/2); 
		 double ScrY = myTable.toScrY(Y+ppPaddleH/2);
		 Paddle  =  new  GRect(ScrX,ScrY,ppPaddleW*SCALE,ppPaddleH*SCALE);  // create a rectangle with the specified dimension
		 Paddle.setFilled(true);  
		 Paddle.setColor(myColor);  										 // set the color of the paddle
		 myTable.getDisplay().add(Paddle); 									// add the paddle to the display
}
	
	public void run() {
		
		
		while(true) {
			Vx = (X - lastX)/TICK;										// X velocity of the paddle
			Vy= (Y- lastY)/TICK;										// Y velocity of the paddle
			lastX  = X;
			lastY = Y;
			myTable.getDisplay().pause(TICK*TIMESCALE); // Time to mS
		}
	}

/**
 * 
 * @return velocity of the paddle in the X direction 
 */
	public double getVx() 		{	
		return Vx;
		
	}
/**
 * 
 * @return velocity of the paddle in the Y direction
 */
	public double getVy() 		{	
		return Vy;
		
	}

/**update the X position of the paddle on the screen 
 * 
 * @param X coordinate
 */
	public void setX(double X) 	{  
		this.X=X;
		double ScrX = myTable.toScrX(this.X-ppPaddleW/2); 
		double ScrY = myTable.toScrY(this.Y+ppPaddleH/2);
		Paddle.setLocation(ScrX,ScrY);	//  Update  display
	}

	
/**update the Y position of the paddle on the screen  
 * 
 * @param Y coordinate
 */
	public void setY(double Y) 	{	//Sets the Y position of the paddle.
		this.Y=Y;
		double ScrX = myTable.toScrX(this.X-ppPaddleW/2); 
		double ScrY = myTable.toScrY(this.Y+ppPaddleH/2);
		Paddle.setLocation(ScrX,ScrY);	//  Update  display
}

/**
 * @return X position of the paddle
 */
	public double getX()	{	
		return X;

	}
	
	/** getY @return double Y */
	public double getY()	{		
		return Y;
	}

	/**	@return double, sign of Vy */
	public double getSgnVy()	{	
		if (Vy<0) 
			return -1.0;
	else 
		return 1.0;
	
	}
	/**
	 *	 determine if the surface of the paddle touch the surface of the paddle.
	 *	@param Sx - X coordinate of paddle
	 *	@param Sy - Y coordinate of paddle
	 *	@return	-  true  if  ball touches the paddle,  false  otherwise.
	 */
	public boolean contact (double Sx, double Sy) { 
		return  (Sy>=(Y-ppPaddleH/2) && Sy<=(Y+ppPaddleH/2));
	}

/**this method return the Paddle object
 * 
 * @return  Paddle object
 */
	public  GRect getPaddle() {
		return Paddle;
	} 

}










































