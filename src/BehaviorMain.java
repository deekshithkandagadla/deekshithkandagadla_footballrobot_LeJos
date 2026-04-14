import lejos.robotics.*;
import lejos.robotics.chassis.Wheel;
import lejos.robotics.chassis.WheeledChassis;
import lejos.robotics.navigation.DifferentialPilot;
import lejos.robotics.navigation.MovePilot;
import lejos.robotics.chassis.Chassis;
import lejos.hardware.Button;

import lejos.robotics.subsumption.*;
import lejos.utility.Delay;
import lejos.hardware.Battery;
import lejos.hardware.BrickFinder;
import lejos.hardware.lcd.LCD;
import lejos.hardware.motor.*;
import lejos.hardware.port.*;
import lejos.hardware.sensor.*;

public class BehaviorMain {

	static Arbitrator arby1;
	// static Arbitrator arby2;

	public static void main(String[] args) {
		
		//Button.ENTER.waitForPressAndRelease();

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
		//BehaviorCatchBall cb = new BehaviorCatchBall(pilot, arm, ir, cid);
		//BehaviorCatchBall cb;

		//Behavior b = new BehaviorRotate(leftMotor, rightMotor, pilot, arm, ir,us1, gs, cid);
		Behavior b1 = new BehaviorForward(leftMotor, rightMotor);
		//*//Behavior b1 = new BehaviorForward(pilot);

		Behavior b5 = new BehaviorTowardBall(leftMotor, rightMotor, ir, us1, cid);
		// Behavior b2 = new BehaviorProximity(leftMotor, rightMotor, us2);
		Behavior b2 = new BehaviorObstacleDetection(leftMotor, rightMotor, us1, gs);
		// Behavior b3 = new SearchBall(left, right, us1, cid);
		// Behavior b4 = new CatchBall(leftMotor, rightMotor, arm, us1, cid);
		Behavior b4 = new BehaviorCatchBall(pilot, arm, ir, cid);
		// Behavior b5 = new BehaviorTowardBall(pilot,us1, cid);
		Behavior b = new BehaviorSearchBall(leftMotor, rightMotor, pilot, arm, ir,us1, gs, cid);
		//BehaviorGoalFinder b7 = new BehaviorGoalFinder(rov3r, arm, us1, cid, ir);
		Behavior b8 = new BehaviorGoalFinder2(leftMotor, rightMotor ,pilot, arm, us1, cid, ir, gs);

		// Behavior b3 = new BehaviorRemote(left, right, ir);
		// Behavior [] behave = {b, b2, b4};
		// Behavior [] behave = {b, b4};
		// Behavior [] behave = {b1, b, b2, b5, b4};

		// Behavior [] behave = { b1, b2, b4, b};
		// Behavior [] behave = { b1, b4, b2};
		Behavior[] behave = { b1, b,  b5, b4, b8, b2};
		//Behavior[] behave = {b};
		
		//Button.ENTER.waitForPressAndRelease();

		arby1 = new Arbitrator(behave);
		// arby2 = new Arbitrator(behave2);
		arby1.go();
		// arby1.stop();
		// Behavior [] behave2 = { b1, b2};
		// arby2 = new Arbitrator(behave2);

		// arby2.go();

		/*
		 * if (us1.distanceValue<4 && cid.colorID==0){ arby1.stop();
		 * 
		 * Behavior [] behave2 = { b1}; arby2 = new Arbitrator(behave2);
		 * System.out.println("Sopped the Arbitrator 1 and Starting the Arbitrator 2");
		 * 
		 * arby2.go(); }
		 */

		// Delay.msDelay(10000);

	}
}




/*
 * class SharedIRSensor extends Thread {
 * 
 * EV3IRSensor ir = new EV3IRSensor(SensorPort.S2); SampleProvider sp =
 * ir.getDistanceMode(); public int control = 0; public int distance = 255;
 * 
 * SharedIRSensor() { this.setDaemon(true); this.start(); }
 * 
 * public void run() { while (true) { float [] sample = new
 * float[sp.sampleSize()]; control = ir.getRemoteCommand(0);
 * sp.fetchSample(sample, 0); if((int)sample[0] == 0) distance = 255; else
 * distance = (int)sample[0]; //System.out.println(distance);
 * //LCD.drawString("Control: " + control, 0, 0); //LCD.drawString("Distance: "
 * + distance + "   ", 0, 1); Thread.yield();
 * 
 * // delay to avoid rapid sampling of sensor
 * 
 * try { Thread.sleep(50); } catch (InterruptedException e) {
 * e.printStackTrace(); }
 * 
 * } } }
 */



/*
 * class IRSensor extends Thread {
 * 
 * 
 * private static int HALF_SECOND = 500;
 * 
 * public void run() { //@SuppressWarnings("resource") EV3IRSensor ir1 = new
 * EV3IRSensor(SensorPort.S2); SampleProvider sp = ir1.getDistanceMode(); int
 * distanceValue = 0; int iteration_threshold = 50; for (int i = 0; i <=
 * iteration_threshold; i++) { float[] sample = new float[sp.sampleSize()];
 * sp.fetchSample(sample, 0); distanceValue = (int)sample[0];
 * System.out.println("Iteration: {}" + i); System.out.println("Distance: {}" +
 * distanceValue); Delay.msDelay(HALF_SECOND); }
 * System.out.println(Battery.getVoltage()); Delay.msDelay(HALF_SECOND * 10);
 * ir1.close(); } }
 * 
 */