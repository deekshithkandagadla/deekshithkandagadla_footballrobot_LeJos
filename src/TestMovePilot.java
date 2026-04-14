import lejos.hardware.motor.Motor;
import lejos.robotics.chassis.Wheel;
import lejos.robotics.chassis.WheeledChassis;
import lejos.robotics.navigation.MovePilot;

public class TestMovePilot extends Thread {
	
	  Wheel wheel1 = WheeledChassis.modelWheel(Motor.A, 43.2).offset(-62.5);
	  Wheel wheel2 = WheeledChassis.modelWheel(Motor.B, 43.2).offset(62.5);
	  WheeledChassis chassis = new WheeledChassis(new Wheel[] { wheel1, wheel2 },
	  WheeledChassis.TYPE_DIFFERENTIAL);
	  MovePilot pilot = new MovePilot(chassis);
	  
	  
	  TestMovePilot(){
			this.setDaemon(true);
			this.start();
		}
	  
	  
		/*
		 * public void run () {
		 * 
		 * pilot.setLinearSpeed(50); System.out.println("Testing Move Pilot Speed" +
		 * pilot.getLinearSpeed() ); pilot.forward();
		 * 
		 * 
		 * }
		 */

}
