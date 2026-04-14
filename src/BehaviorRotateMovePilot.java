import lejos.hardware.motor.EV3LargeRegulatedMotor;
import lejos.hardware.motor.EV3MediumRegulatedMotor;
import lejos.hardware.motor.Motor;
import lejos.hardware.port.MotorPort;
import lejos.hardware.port.TachoMotorPort;
import lejos.robotics.*;
import lejos.robotics.chassis.Wheel;
import lejos.robotics.chassis.WheeledChassis;
import lejos.robotics.navigation.MovePilot;
import lejos.robotics.subsumption.*;


public class BehaviorRotateMovePilot implements Behavior {
	
	
	
	
	 RegulatedMotor right = new EV3LargeRegulatedMotor((TachoMotorPort) Motor.A);
	  RegulatedMotor left = new EV3LargeRegulatedMotor(MotorPort.B); 
	  EV3MediumRegulatedMotor arm = new EV3MediumRegulatedMotor(MotorPort.C);

	  Wheel wheel1 = WheeledChassis.modelWheel(right, 43.2).offset(-62.5);
	  Wheel wheel2 = WheeledChassis.modelWheel(left, 43.2).offset(62.5);
	  WheeledChassis chassis = new WheeledChassis(new Wheel[] { wheel1, wheel2 },
	  WheeledChassis.TYPE_DIFFERENTIAL);
	  MovePilot pilot = new MovePilot(chassis);
		
	/*public BehaviorRotateMovePilot(MovePilot pilot) {
		//this.pilot = pilot;
		
	}*/
	
	@Override
	public boolean takeControl() {
		return true;
	}

	@Override
	public void action() {
		pilot.travel(42);
		pilot.setLinearSpeed(50);
		pilot.rotate(30);
		
		arm.setSpeed(10);
		arm.rotate(-30);
		arm.stop();
		//left.setSpeed(100);
		//right.setSpeed(100);
		//left.forward();
		//right.forward();
		//left.backward();
		//right.backward();
	}

	@Override
	public void suppress() {
		//left.setAcceleration(-10);
		//right.setAcceleration(-10);
		// nothing to suppress
		
		pilot.stop();
		
	}
	
	

}
