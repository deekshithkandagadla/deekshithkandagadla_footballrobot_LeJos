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

public class CatchBall implements Behavior {
	
	RegulatedMotor arm;
	RegulatedMotor left;
	RegulatedMotor right;
	UltraSonicSensor1 us1;
	ColorSensorColorID cid;
	//ColorSensor2 cs2;
	boolean CatchtheBall = false;
	
	
	public CatchBall(RegulatedMotor left, RegulatedMotor right, RegulatedMotor arm, UltraSonicSensor1 us1, ColorSensorColorID cid) {
		this.left=left;
		this.right=right;
		this.arm = arm;
		this.us1 = us1;
		this.cid = cid;
		
		System.out.println(us1.distanceValue);
	}
	
	@Override
	public boolean takeControl() {
		System.out.println("Distance Value is" + us1.distanceValue + "Color ID is" + cid.colorID);
		return ((us1.distanceValue <6) && (cid.colorID==0));
		
	}

	@Override
	public void action() {
		
		System.out.println("Trying to catch the ball");
		
		CatchtheBall = true;
		//left.stop();
		//right.stop();
		//left.backward();
		//right.backward();
		//Delay.msDelay(500);
		
		left.rotate(-40, true);
		right.rotate(-40);
		
		left.rotate(25, true);
		right.rotate(-25);
		//left.rotate(-45);
		//right.rotate(45);
		arm.setSpeed(10);
		arm.rotate(-30);
		Delay.msDelay(2000);
		arm.stop();
		//arm.stop();
		//left.backward();
		//right.backward();
		CatchtheBall = false;
	}

	@Override
	public void suppress() {
		
		
		while(CatchtheBall) {Thread.yield();}
		// nothing to suppress
		
		
	}
	

}
