import lejos.hardware.lcd.LCD;
import lejos.robotics.*;
import lejos.robotics.navigation.Move;
import lejos.robotics.navigation.MoveListener;
import lejos.robotics.navigation.MovePilot;
import lejos.robotics.navigation.MoveProvider;
import lejos.robotics.subsumption.*;
import lejos.utility.Delay;


public class BehaviorDefenceMoves implements Behavior {
	//PerpetualListener pl;
	RegulatedMotor left;
	RegulatedMotor right;
	RegulatedMotor arm;
	MovePilot pilot;
	IRSensor ir;
	//BehaviorCatchBall bc;
	Ev3UltrasonicSensor us1;
	GyroSensor gs;
	//UltraSonicSensor2 us2; 
	ColorSensorColorID cid;
	float horizontalwalldistance =100;
	boolean Rotate = false;
	int numrotation =0;
	
	public BehaviorDefenceMoves(RegulatedMotor left, RegulatedMotor right, MovePilot pilot, RegulatedMotor arm, IRSensor ir, Ev3UltrasonicSensor us1, GyroSensor gs, ColorSensorColorID cid) {
		this.left = left;
		this.right = right;
		this.pilot = pilot;
		this.arm = arm;
		this.ir = ir;
		this.us1 = us1;
		this.gs = gs;
		//this.us2 = us2;
		this.cid = cid;
	}
	
	
	//@Override
	public boolean takeControl() {
		//return true;
	
		
		return ((us1.distanceValue<20 ));
		//return true;
		//return (ir.distance >27 && ir.distance !=0 );
		
		//return (us1.distanceValue<=6&& cid.colorID==0 && arm.getTachoCount()<0); 
	}

	//@Override
	public void action() {
		//pilot.addMoveListener(pl);
	
		
		Rotate=true;
		pilot.setAngularSpeed(50);
		
		
		System.out.println("Rotating to search the ball");
		
		pilot.setLinearSpeed(50);
		pilot.setAngularSpeed(20);
		//right.rotate(-90);
		if (gs.Gyrovalue==0) {
			//pilot.travel(300);
			pilot.rotate(90);
			pilot.stop();
			pilot.travel(20);
		}
		
		//Delay.msDelay(100);
		
		 
		//pilot.rotate(45);
		//pilot.stop();
		//pilot.rotate(-45);
		//pilot.stop();
		//pilot.rotate(-45);
		//pilot.stop();
		//pilot.rotate(45);
		//pilot.stop();
		//pilot.travel(75);
		//pilot.stop();	
		
		pilot.travel(horizontalwalldistance);
		
		//int gyrolog = gs.Gyrovalue;
		//int numrotation = (gyrolog/360)-90;
		//System.out.println("Gyro Angle");
		//int anglecorrection;
		Delay.msDelay(200);
		//System.out.println("Gyro Angle, " + gs.Gyrovalue);
		
		//if (gs.Gyrovalue ==90) {
		//pilot.travel(20);
		//}
		
	Rotate= false;
	}

	//@Override
	public void suppress() {
		while(Rotate) {Thread.yield();
		//left.setAcceleration(-10);
		//right.setAcceleration(-10);
		// nothing to suppress
		//left.stop();
		//right.stop();
		Rotate= false;
		pilot.stop();
		
		
		}
	}
	

}
