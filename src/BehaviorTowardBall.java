import lejos.robotics.*;
import lejos.robotics.navigation.MovePilot;
import lejos.robotics.subsumption.*;


public class BehaviorTowardBall implements Behavior {

	 MovePilot pilot;
	 IRSensor ir;
	 RegulatedMotor left; 
	 RegulatedMotor right;
	 Ev3UltrasonicSensor us1;
	//UltraSonicSensor2 us2;
	ColorSensorColorID cid;
	float walldistance =170;
	boolean searchball = false;
	boolean catchready = false;
	//BehaviorCatchBall bc;
		
	public BehaviorTowardBall(RegulatedMotor left, RegulatedMotor right, IRSensor ir, Ev3UltrasonicSensor us1, ColorSensorColorID cid) {
		//this.pilot = pilot;
		this.left = left;
		this.right = right;
		this.ir = ir;
		this.us1 = us1;
		this.cid = cid;
		
	}
	
	@Override
	public boolean takeControl() {
		//boolean control = ((ir.distance>45) && (ir.distance>6) && catchready==false);
		boolean control = ((ir.distance<25));
		if (control) {
			
			System.out.println("Going Toward the ball");
			
			left.stop();
			right.stop();
			
		
		}
		return control;
		
	}

	@Override
	public void action() {
		searchball = true;
		left.setSpeed(100);
		right.setSpeed(100);
		left.rotate(100, true);
		right.rotate(100);
		
		//pilot.setLinearSpeed(50);
		//pilot.forward();
		
		
		//pilot.setLinearSpeed(50);
		//pilot.forward();
		
		if (ir.distance<=6){
			catchready = true;
			
			//pilot.stop();
			left.stop();
			right.stop();
			
			//pilot.stop();
			
		}
		//Thread.yield();
		searchball = false;
		
		//left.setSpeed(100);
		//right.setSpeed(100);
		//left.forward();
		//right.forward();
		//left.backward();
		//right.backward();
	}

	@Override
	public void suppress() {
		
		while(searchball) {Thread.yield();
		
		searchball = false;
		left.stop();
		right.stop();
		
		
	
		}
		
		//pilot.setLinearAcceleration(-10);
		//left.setAcceleration(-10);
		//right.setAcceleration(-10);
		// nothing to suppress
		
		
	}
	
	

}
