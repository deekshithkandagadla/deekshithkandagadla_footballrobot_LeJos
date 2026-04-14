import lejos.robotics.RegulatedMotor;
import lejos.robotics.navigation.MoveListener;
import lejos.robotics.navigation.MovePilot;
import lejos.robotics.subsumption.Behavior;


public class BehaviorObstacleDetection implements Behavior {
	MoveListener ml;
	//MovePilot pilot;
	RegulatedMotor left;
	RegulatedMotor right;
	//SharedIRSensor ir;
	//UltraSonicSensor2 us2;
	Ev3UltrasonicSensor us1;
	GyroSensor gs;
	boolean control = false;
	boolean backing_up = false;
	
	
	//public BehaviorProximity(RegulatedMotor left, RegulatedMotor right, UltraSonicSensor1 us1)
	public BehaviorObstacleDetection(RegulatedMotor left,RegulatedMotor right, Ev3UltrasonicSensor us1, GyroSensor gs)
	{
		this.left = left;
		this.right = right;
		//this.ir = ir;
		//this.pilot =pilot;
		//this.us2=us2;
		this.gs = gs;
		this.us1 = us1;
		//pilot.setLinearSpeed(10);
		//pilot.setAngularSpeed(15);
	}
	
	@Override
	public boolean takeControl() {
		//return (ir.distance < 20 || us1.distanceValue < 20 );
		//return (ir.distance < 40 );
		control = ((us1.distanceValue < 15));
		/*
		 * if (control) { //left.stop(); //right.stop(); pilot.stop();
		 * 
		 * }
		 */
		return control;
	}

	@Override
	public void action() {
		System.out.println("Avoiding obstacles");
		backing_up = true;
		
		System.out.println("Gyro Angle"+gs);
		//left.stop();
		//right.stop();
		right.setSpeed(100);
		//pilot.travelArc(0, 0);
		//pilot.travel(-10);
		//pilot.rotate(380);;
		left.rotate(-400, true);
		right.rotate(-400);
		//pilot.setLinearSpeed(10);
		
		//pilot.setAngularSpeed(15);
		//pilot.rotate(30);
		//pilot.setLinearSpeed(25);
		//pilot.travel(30);
		left.rotate(350, true);
		right.rotate(-350);
		
		backing_up = false;
	}

	@Override
	public void suppress() {
		// Wait until backup done
		while(backing_up) {Thread.yield();
		}
		//left.stop();
		//right.stop();
	}
}
