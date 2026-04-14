import lejos.robotics.*;
import lejos.robotics.navigation.MovePilot;
import lejos.robotics.subsumption.*;


public class BehaviorForward implements Behavior {

	RegulatedMotor left;
	RegulatedMotor right;
	//MovePilot pilot;
		
	public BehaviorForward(RegulatedMotor left, RegulatedMotor right)
	//public BehaviorForward(MovePilot pilot)
	{
		this.left = left;
		this.right = right;
		//this.pilot = pilot;
	}
	
	//@Override
	public boolean takeControl() {
		return true;
	
		
	}

	//@Override
	public void action() {
		left.setSpeed(100);
		right.setSpeed(100);
		//pilot.setLinearSpeed(50);
		//pilot.forward();
		left.forward();
		right.forward();
		System.out.println("Left Motor TachoCount" + left.getTachoCount());
		System.out.println("Right Motor TachoCount" + right.getTachoCount());
		//left.backward();
		//right.backward();
	}

	//@Override
	public void suppress() {
		//left.setAcceleration(-10);
		//right.setAcceleration(-10);
		// nothing to suppress
		
	
	}
	
	

}
