import java.util.ArrayList;

import lejos.hardware.BrickFinder;
import lejos.hardware.motor.EV3LargeRegulatedMotor;
import lejos.robotics.RegulatedMotor;
import lejos.robotics.geometry.Line;
import lejos.robotics.geometry.Rectangle;
import lejos.robotics.mapping.LineMap;
import lejos.robotics.navigation.DestinationUnreachableException;
import lejos.robotics.navigation.DifferentialPilot;
import lejos.robotics.navigation.MovePilot;
import lejos.robotics.navigation.Navigator;
import lejos.robotics.navigation.Pose;
import lejos.robotics.navigation.Waypoint;
import lejos.robotics.objectdetection.FeatureDetector;
import lejos.robotics.pathfinding.Path;
import lejos.robotics.pathfinding.ShortestPathFinder;
import lejos.robotics.subsumption.Behavior;
import lejos.utility.Delay;

public class BehaviorGoalFinder2 implements Behavior {
	
		RegulatedMotor left;
		RegulatedMotor right;
		RegulatedMotor arm;
	    MovePilot pilot;
	    //float Gyrovalue=0;
		//DifferentialPilot rov3r;
		//RegulatedMotor left;
		//RegulatedMotor right;
		Ev3UltrasonicSensor us1;
		ColorSensorColorID cid;
		IRSensor ir;
		GyroSensor gs;
		//FeatureDetector fd;
		//Arbitrator arby1;
		//ColorSensor2 cs2;
		boolean goalnavigation = false;
		
		boolean control = false;
		
		
		//FieldNavigator fn;
		//FieldLineMap fm;
		//FieldNavigator fn;
		//BehaviorGoalFinder bgf;
		//BehaviorCatchBall cb;
		int rotationSpeed = 50;
	
	
	//double trackWidth = 11.6; // change this accordingly, unit is cm	
	
	 public BehaviorGoalFinder2( RegulatedMotor left, RegulatedMotor right, MovePilot pilot, RegulatedMotor arm, Ev3UltrasonicSensor us1, ColorSensorColorID cid, IRSensor ir,GyroSensor gs) {
		  this.left=left;
		  this.right=right; 
		  this.arm = arm; 
		  this.us1 = us1; 
		  this.cid = cid;
		  this.ir = ir;
		  this.gs =gs;
		  //this.rov3r = rov3r;
		  //this.cb = cb;
		  this.pilot = pilot;
	 }
	  
	@Override
	public boolean takeControl() {
		control = (cid.colorID==0);
		//control = (  (ir.distance ==0) && (cid.colorID==0));
		//control = (  (ir.distance ==0) && (cid.colorID==0) && (cb.holdball));
		//control = (  (ir.distance ==0) && (cid.colorID==0) );
		
		//control =true;
		if (control) {
			
			System.out.println("Jumping to Navigation");
		}
		
		return control;
	}

	@Override
	public void action() {
		
		goalnavigation = true;
		
		left.setSpeed(rotationSpeed);
        right.setSpeed(rotationSpeed);
        left.forward();
        right.backward();// Rotate until gyro angle is close to 0
        while (true) {
            //gyroSampleProvider.fetchSample(gyroSample, 0);
            float angle = gs.Gyrovalue;
        	System.out.println("Gyro Angle" +angle);

            // Normalize angle to be within 0 to 360 degrees
            float normalizedAngle = (angle % 360 + 360) % 360;

            System.out.println("Gyro Angle: " + normalizedAngle);

            // Check if the gyro angle is close to 0
            if (Math.abs(normalizedAngle) <= 91&& Math.abs(normalizedAngle) >= 88) {
                System.out.println("Gyro Angle close to 0. Stopping rotation.");
                left.stop(true);
                right.stop();
                break;
            }

			/*
			 * try { Thread.sleep(50); } catch (InterruptedException e) {
			 * e.printStackTrace(); }
			 */
        }
        while (true) {
            //ultrasonicSampleProvider.fetchSample(ultrasonicSample, 0);
            //float distance = ultrasonicSample[0] * 100; // Convert to centimeters

            System.out.println("Ultrasonic Distance: " + us1.distanceValue + " cm");

            if (us1.distanceValue <= 30) {
                System.out.println("Distance less than 15 cm. Stopping movement.");
                left.stop(true);
                right.stop();
                break;
            }

            // Move straight
            left.forward();
            right.forward();
        }
        
        while (true) {
            //gyroSampleProvider.fetchSample(gyroSample, 0);
            float angle = gs.Gyrovalue;

            // Normalize angle to be within 0 to 360 degrees
            float normalizedAngle = (angle % 360 + 360) % 360;

            System.out.println("Gyro Angle: " + normalizedAngle);

            // Check if the gyro angle is close to 0
            if (Math.abs(normalizedAngle) <= 6.0) {
                System.out.println("Gyro Angle close to 0. Stopping rotation.");
                left.stop(true);
                right.stop();
                break;
            }

			/*
			 * try { Thread.sleep(50); } catch (InterruptedException e) {
			 * e.printStackTrace(); }
			 */
            
            left.backward();
            right.forward();
        }
       
        
        while (true) {
            //ultrasonicSampleProvider.fetchSample(ultrasonicSample, 0);
            //float distance = ultrasonicSample[0] * 100; // Convert to centimeters

            System.out.println("Ultrasonic Distance: " + us1.distanceValue + " cm");

            if (us1.distanceValue <= 32.6) {
                System.out.println("Distance greater than 33 cm. Stopping forward movement.");
                left.stop(true);
                right.stop();
                break;
            }

            // Move forward
            left.forward();
            right.forward();
        }
        
        
        
		
		//System.out.println("Starting navigation" + pilot.getLinearSpeed());
		
		
		goalnavigation = false;
		
	}

	@Override
	public void suppress() {
		while(goalnavigation) {Thread.yield();
		goalnavigation=false;
		//rov3r.stop();
		}
				
		
	}
}

