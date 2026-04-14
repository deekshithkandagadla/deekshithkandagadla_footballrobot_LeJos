import lejos.hardware.lcd.LCD;
import lejos.hardware.motor.*;
import lejos.hardware.port.*;
import lejos.hardware.sensor.*;
import lejos.hardware.BrickFinder;
import lejos.hardware.Button;
import lejos.robotics.RegulatedMotor;
import lejos.robotics.chassis.Chassis;
import lejos.robotics.chassis.Wheel;
import lejos.robotics.chassis.WheeledChassis;
import lejos.robotics.navigation.*;
import lejos.utility.Delay;


public class PerpetualListener extends Thread implements MoveListener {
	//public static void main(String [] args) {
		//double diam = DifferentialPilot.WHEEL_SIZE_EV3;
		//double trackwidth = 15.2;

		PerpetualListener listener = new PerpetualListener(); 
	
		RegulatedMotor leftMotor = new EV3LargeRegulatedMotor(BrickFinder.getLocal().getPort("A"));
		RegulatedMotor rightMotor = new EV3LargeRegulatedMotor(BrickFinder.getLocal().getPort("B"));
		RegulatedMotor arm = new EV3MediumRegulatedMotor(BrickFinder.getLocal().getPort("C"));
		// Define Wheel Diameter and offset
		//final double wheelDiameter = 4.32; // Replace wth your wheel diameter in centimeters
		//final double trackWidth = 11.45; // Replace with your track width in centimeters
		final double wheelDiameter = 43.2;
		final double trackWidth = 57.25;
		
		// Create Wheel objects
		Wheel leftWheel = WheeledChassis.modelWheel(leftMotor, wheelDiameter).offset(-trackWidth);
		Wheel rightWheel = WheeledChassis.modelWheel(rightMotor, wheelDiameter).offset(trackWidth);
		// Create Chassis
		Chassis chassis = new WheeledChassis(new Wheel[] { leftWheel, rightWheel }, WheeledChassis.TYPE_DIFFERENTIAL);
		// Create MovePilot with the custom chassis
		MovePilot rov3r = new MovePilot(chassis);

	
		//DifferentialPilot rov3r = new DifferentialPilot(diam, trackwidth, Motor.C, Motor.B);
		//rov3r.addMoveListener(listener);
		
		EV3UltrasonicSensor us1 = new EV3UltrasonicSensor(SensorPort.S2);
		SensorMode distMode = us1.getMode("Distance");
		//EV3IRSensor ir = new EV3IRSensor(SensorPort.S4);
		//SensorMode distMode = ir.getMode("Distance");
		/*
		 * int distance = 0; rov3r.setLinearSpeed(50); rov3r.setAngularSpeed(50);
		 * 
		 * rov3r.forward(); while(!Button.ESCAPE.isDown()) {
		 * 
		 * float [] sample = new float[distMode.sampleSize()];
		 * distMode.fetchSample(sample, 0); distance = (int)sample[0];
		 * 
		 * LCD.drawString("DIST:     ", 0, 2); LCD.drawInt(distance, 3, 5, 2);
		 * 
		 * if(distance < 70 && distance != 0) { rov3r.travel(-20); rov3r.rotate(45);
		 * rov3r.forward(); } Delay.msDelay(100); } us1.close();
		 */
	//}

	public void moveStarted(Move move, MoveProvider mp) {
		
		
	}

	public void moveStopped(Move move, MoveProvider mp) {
		LCD.drawString("Moved " + (int)move.getDistanceTraveled() + " cm  ", 0, 4);
		
		System.out.println("Moved " + (int)move.getDistanceTraveled() + " cm ");
	}
}