import lejos.hardware.motor.EV3LargeRegulatedMotor;
import lejos.hardware.motor.EV3MediumRegulatedMotor;
import lejos.hardware.motor.Motor;
import lejos.hardware.port.MotorPort;
import lejos.robotics.RegulatedMotor;
import lejos.robotics.chassis.Wheel;
import lejos.robotics.chassis.WheeledChassis;
import lejos.robotics.navigation.MovePilot;
import lejos.robotics.subsumption.Behavior;
import lejos.utility.Delay;

public class SearchBall implements Behavior {
	
	//RegulatedMotor arm;
	RegulatedMotor left;
	RegulatedMotor right;
	Ev3UltrasonicSensor us1;
	//ColorSensor2 cs2;
	ColorSensorColorID cid;
	GyroSensor gs;
	boolean FoundBall = false;
	
	
	public SearchBall(RegulatedMotor left, RegulatedMotor right, Ev3UltrasonicSensor us1, ColorSensorColorID cid, GyroSensor gs ) {
		this.left=left;
		this.right=right;
		//this.arm = arm;
		this.us1 = us1;
		this.cid = cid;
		this.gs = gs;
		
		System.out.println(us1.distanceValue);
	}
	
	@Override
	public boolean takeControl() {
		System.out.println("Distance Value is" + us1.distanceValue + "Color ID is" + cid.colorID);
		return ((us1.distanceValue <40) && (cid.colorID==0));
		
	}

	@Override
	public void action() {
		
		System.out.println("Trying to catch the ball");
		
		FoundBall = true;
		left.stop();
		right.stop();
		left.forward();
		right.forward();
		Delay.msDelay(500);
		left.stop();
		right.stop();
		
		//left.rotate(5);
		//right.rotate(-5);
		//arm.stop();
		//left.backward();
		//right.backward();
		FoundBall  = false;
	}

	@Override
	public void suppress() {
		
		while(FoundBall) {Thread.yield();}
		// nothing to suppress
		
		
	}
	

}
