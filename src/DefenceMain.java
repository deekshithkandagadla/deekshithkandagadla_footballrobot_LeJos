import lejos.hardware.BrickFinder;
import lejos.hardware.Button;
import lejos.hardware.motor.EV3LargeRegulatedMotor;
import lejos.hardware.motor.EV3MediumRegulatedMotor;
import lejos.robotics.RegulatedMotor;
import lejos.robotics.chassis.Chassis;
import lejos.robotics.chassis.Wheel;
import lejos.robotics.chassis.WheeledChassis;
import lejos.robotics.navigation.DifferentialPilot;
import lejos.robotics.navigation.MovePilot;
import lejos.robotics.subsumption.Arbitrator;
import lejos.robotics.subsumption.Behavior;

public class DefenceMain {
	static Arbitrator arby1;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		// initialize left and right motors
				RegulatedMotor leftMotor = new EV3LargeRegulatedMotor(BrickFinder.getLocal().getPort("A"));
				RegulatedMotor rightMotor = new EV3LargeRegulatedMotor(BrickFinder.getLocal().getPort("B"));
				RegulatedMotor arm = new EV3MediumRegulatedMotor(BrickFinder.getLocal().getPort("C"));
				// Define Wheel Diameter and offset
				//final double wheelDiameter = 4.32; // Replace wth your wheel diameter in centimeters
				//final double trackWidth = 11.45; // Replace with your track width in centimeters
				final double wheelDiameter = 43.2;
				final double trackWidth = 56.25;
				
				// Create Wheel objects
				Wheel leftWheel = WheeledChassis.modelWheel(leftMotor, wheelDiameter).offset(-trackWidth);
				Wheel rightWheel = WheeledChassis.modelWheel(rightMotor, wheelDiameter).offset(trackWidth);
				// Create Chassis
				Chassis chassis = new WheeledChassis(new Wheel[] { leftWheel, rightWheel }, WheeledChassis.TYPE_DIFFERENTIAL);
				// Create MovePilot with the custom chassis
				MovePilot pilot = new MovePilot(chassis);
				
				
				double diam = DifferentialPilot.WHEEL_SIZE_EV3;  // change this accordingly, unit is cm
				double trackWidth1 = 11.25; // change this accordingly, unit is cm

				// Switch these two motor ports accordingly
				
				
				DifferentialPilot rov3r = new DifferentialPilot(diam, trackWidth1, leftMotor, rightMotor);

				IRSensor ir = new IRSensor();
				Ev3UltrasonicSensor us1 = new Ev3UltrasonicSensor();
				// UltraSonicSensor2 us2 = new UltraSonicSensor2();
				ColorSensorColorID cid = new ColorSensorColorID();
				GyroSensor gs = new GyroSensor();
				
				Behavior b1 = new BehaviorForward(leftMotor, rightMotor);
				Behavior b5 = new BehaviorTowardBall(leftMotor, rightMotor, ir, us1, cid);
				Behavior b2 = new BehaviorObstacleDetection(leftMotor, rightMotor, us1, gs);
				Behavior b4 = new BehaviorDefenceSearchBall(leftMotor, rightMotor, pilot, arm, ir,us1, gs, cid);
				Behavior b3 = new BehaviorDefenceMoves(leftMotor, rightMotor, pilot, arm, ir,us1, gs, cid);
				
				Behavior[] behave = { b1, b3, b4, b5, b2};
				//Behavior[] behave = {b};
				
				Button.ESCAPE.waitForPressAndRelease();

				arby1 = new Arbitrator(behave);
				// arby2 = new Arbitrator(behave2);
				arby1.go();

	}

}
