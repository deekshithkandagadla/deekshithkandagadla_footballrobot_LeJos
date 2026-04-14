import lejos.hardware.motor.EV3LargeRegulatedMotor;
import lejos.hardware.motor.EV3MediumRegulatedMotor;
import lejos.hardware.motor.Motor;
import lejos.hardware.port.MotorPort;
import lejos.robotics.RegulatedMotor;
import lejos.robotics.chassis.Wheel;
import lejos.robotics.chassis.WheeledChassis;
import lejos.robotics.navigation.MovePilot;
import lejos.robotics.objectdetection.FeatureDetector;
import lejos.robotics.subsumption.Arbitrator;
import lejos.robotics.subsumption.Behavior;
import lejos.utility.Delay;

public class BehaviorCatchBall implements Behavior {
	MovePilot pilot;
	RegulatedMotor arm;
	//RegulatedMotor left;
	//RegulatedMotor right;
	//UltraSonicSensor1 us1;
	ColorSensorColorID cid;
	FeatureDetector fd;
	IRSensor ir;
	//Arbitrator arby1;;
	//ColorSensor2 cs2;
	boolean holdball = false;
	boolean CatchtheBall = false;
	boolean control = false;
	BehaviorTowardBall btb;
	
	
	
	  public BehaviorCatchBall(MovePilot pilot, RegulatedMotor arm, IRSensor ir, ColorSensorColorID cid) {
		  //this.left=left;
		  //this.right=right; 
		  this.pilot=pilot;
		  this.arm = arm; 
		  //this.us1 = us1; 
		  this.cid = cid;
		  this.ir = ir;
		  //this.arby1 = arby1;
		  //this.pilot = pilot;
	  
	  //System.out.println(us1.distanceValue); 
		  }
	 
	
	//@Override
	public boolean takeControl() {
		
		//System.out.println("Distance Value is" + us1.distanceValue + "Color ID is" + cid.colorID);
		control = (  (ir.distance <6) && (cid.colorID==0) && arm.getTachoCount()==0);
		//control = (  (ir.distance <6) && btb.catchready && holdball==false );
		//boolean control = ( (cid.colorID==0));
		if (control) {
		
		//left.stop();
		//right.stop();
		pilot.stop();
		System.out.println("Arm Position before catching the ball " + arm.getTachoCount());	
		
		}
		return control;
	}

	//@Override
	public void action() {
		
		System.out.println("Trying to catch the ball");
		
		CatchtheBall = true;
		arm.setSpeed(30);
		arm.rotate(-45);
		arm.stop();
		holdball = true;
		
		System.out.println("Arm Position after catching the ball " + arm.getTachoCount());
		
		//arby1.notifyAll();
		//arby1.stop();
		//arm.endSynchronization();
		//arm.getTachoCount();
		CatchtheBall = false;
		
		Delay.msDelay(2000);
		//arm.stop();
		
	}

	//@Override
	public void suppress() {
		
	while(CatchtheBall) {Thread.yield();
	arm.stop();
	arm.close();
	CatchtheBall = false;
	//control=false;
	//arby1.stop();
	}
		// nothing to suppress
		
		
	}
	

}
