import lejos.robotics.RegulatedMotor;
import lejos.robotics.subsumption.Behavior;


public class BehaviorProximity implements Behavior {

	RegulatedMotor left;
	RegulatedMotor right;
	//SharedIRSensor ir;
	UltraSonicSensor2 us2;
	boolean backing_up = false;
	
	//public BehaviorProximity(RegulatedMotor left, RegulatedMotor right, UltraSonicSensor1 us1)
	public BehaviorProximity(RegulatedMotor left, RegulatedMotor right, UltraSonicSensor2 us2)
	{
		this.left = left;
		this.right = right;
		//this.ir = ir;
		this.us2=us2;
	}
	
	@Override
	public boolean takeControl() {
		//return (ir.distance < 20 || us1.distanceValue < 20 );
		//return (ir.distance < 40 );
		return ((us2.distanceValue < 20));
	}

	@Override
	public void action() {
		System.out.println("Avoiding obstacles");
		backing_up = true;
		//left.stop();
		//right.stop();
		//left.setSpeed(100);
		//right.setSpeed(100);
		left.rotate(-300, true);
		right.rotate(-300);
		
		left.rotate(350, true);
		right.rotate(-350);
		
		backing_up = false;
	}

	@Override
	public void suppress() {
		// Wait until backup done
		while(backing_up) {Thread.yield();}
		//left.stop();
		//right.stop();
	}
}
