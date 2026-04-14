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

public class BehaviorSearchbackup implements Behavior {
	
	//RegulatedMotor arm;
	RegulatedMotor left;
	RegulatedMotor right;
	Ev3UltrasonicSensor us1;
	//MovePilot pilot;
	//UltraSonicSensor2 us2;
	//ColorSensor2 cs2;
	ColorSensorColorID cid;
	GyroSensor gs;
	IRSensor ir;
	boolean SearchBall = false;
	boolean control = false;
	BehaviorCatchBall bc;
	boolean ballfound = false;
	
	
	public BehaviorSearchbackup(RegulatedMotor left, RegulatedMotor right,  Ev3UltrasonicSensor us1, ColorSensorColorID cid, GyroSensor gs, IRSensor ir ) {
		this.left=left;
		this.right=right;
		//this.pilot = pilot;
		//this.arm = arm;
		this.us1 = us1;
		this.cid = cid;
		this.gs = gs;
		this.ir = ir;
		
		
	}
	
	//@Override
	public boolean takeControl() {
		control = ((ir.distance >29 && ir.distance !=0));
		
		/*
		 * if (control) { pilot.stop(); //left.stop(); //right.stop();
		 * 
		 * }
		 */
		//pilot.setLinearSpeed(20);
		//pilot.setAngularSpeed(15);
		
		
		return control;
		
	}

	//@Override
	public void action() {
		
		System.out.println("Searching the ball");
		
		SearchBall = true;
		left.setSpeed(100);
		right.setSpeed(100);
		
		
		//pilot.travel(10);
			
		//pilot.rotate(360);
		//Delay.msDelay(1500);
		//pilot.arc(10, 90);
		//Delay.msDelay(1500);
		//pilot.rotate(360);
		//Delay.msDelay(1500);
		//pilot.arc(10, 90);
		
		
		
		
		left.forward();
		right.forward();
		Delay.msDelay(2000);
		//left.stop();
		//right.stop();
		
		left.rotate(5);
		right.rotate(-5);
		//arm.stop();
		//left.backward();
		//right.backward();
		SearchBall  = false;
		
	}
	//@Override
	public void suppress() {
		
		while(SearchBall) {Thread.yield();
		//pilot.stop();
		left.stop();
		right.stop();
		left.close();
		right.close();
		
		
		}
		// nothing to suppress
		
		
	}
	

}
