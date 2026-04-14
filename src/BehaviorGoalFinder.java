import java.util.ArrayList;

import lejos.hardware.BrickFinder;
import lejos.hardware.motor.EV3LargeRegulatedMotor;
import lejos.robotics.RegulatedMotor;
import lejos.robotics.geometry.Line;
import lejos.robotics.geometry.Rectangle;
import lejos.robotics.mapping.LineMap;
import lejos.robotics.navigation.DestinationUnreachableException;
import lejos.robotics.navigation.DifferentialPilot;
import lejos.robotics.navigation.Navigator;
import lejos.robotics.navigation.Pose;
import lejos.robotics.navigation.Waypoint;
import lejos.robotics.objectdetection.FeatureDetector;
import lejos.robotics.pathfinding.Path;
import lejos.robotics.pathfinding.ShortestPathFinder;
import lejos.robotics.subsumption.Behavior;
import lejos.utility.Delay;

public class BehaviorGoalFinder implements Behavior {
	
	    RegulatedMotor arm;
		DifferentialPilot rov3r;
		//RegulatedMotor left;
		//RegulatedMotor right;
		Ev3UltrasonicSensor us1;
		ColorSensorColorID cid;
		IRSensor ir;
		FeatureDetector fd;
		//Arbitrator arby1;
		//ColorSensor2 cs2;
		boolean goalnavigation = false;
		
		boolean control = false;
		
		//FieldNavigator fn;
		//FieldLineMap fm;
		FieldNavigator fn;
		BehaviorGoalFinder bgf;
		BehaviorCatchBall cb;
	
	//RegulatedMotor leftMotor = new EV3LargeRegulatedMotor(BrickFinder.getLocal().getPort("A"));
	//RegulatedMotor rightMotor = new EV3LargeRegulatedMotor(BrickFinder.getLocal().getPort("B"));
	
	//double diam = DifferentialPilot.WHEEL_SIZE_NXT1;  // change this accordingly, unit is cm
	//double diam = DifferentialPilot.WHEEL_SIZE_EV3;  // change this accordingly, unit is cm
	double trackWidth = 11.6; // change this accordingly, unit is cm

	// Switch these two motor ports accordingly
	
	
	
	
	//DifferentialPilot rov3r = new DifferentialPilot(diam, trackWidth, left, right);
	
	
	 public BehaviorGoalFinder( DifferentialPilot rov3r, RegulatedMotor arm, Ev3UltrasonicSensor us1, ColorSensorColorID cid, IRSensor ir) {
		  //this.left=left;
		  //this.right=right; 
		  this.arm = arm; 
		  this.us1 = us1; 
		  this.cid = cid;
		  this.ir = ir;
		  this.rov3r = rov3r;
		  
	 }
	 
	 
	 
	 
	//@Override
	public boolean takeControl() {
		
		//control = (  (ir.distance ==0) && (cid.colorID==0) && (cb.holdball));
		control = (  (ir.distance ==0) && (cid.colorID==0) );
		
		if (control) {
			System.out.println("Jumping to Navigation");
		}
		
		return control;
	}

	//@Override
	public void action() {
		//rov3r.setLinearSpeed(10);
		//rov3r.travel(5);
		//Delay.msDelay(1000);
		//rov3r.stop();
		
		
		
		
		goalnavigation = true;
		System.out.println("Starting navigation" + rov3r.getLinearSpeed());
		BehaviorGoalFinder tester = new BehaviorGoalFinder(rov3r, arm, us1, cid, ir);
		LineMap map = tester.initialize();
		System.out.println("Map" +map.getBoundingRect());
		
		
		
		rov3r.setLinearSpeed(6);	// 6 cm/s for linear movement
		rov3r.setAngularSpeed(45);	// 45 degree/s for rotation in place
		rov3r.setLinearAcceleration(500);	// gradually increase to the desired linear speed
		// rov3r.travel(5);
		//left.rotate(10, true);
		//right.rotate(10);

	    Navigator nav = new Navigator(rov3r);
	    //rov3r.setAngularSpeed(50);
	    
	   
		
		ShortestPathFinder pathPlanner = new ShortestPathFinder(map);
		pathPlanner.lengthenLines((float)trackWidth * 1.2f);	// min distance away from the line
		
		System.out.println("map was loaded");
		
		try {
			System.out.println("getting the starting point and the end point for the navigation");
			//Pose start = new Pose(10.0f, 40.0f, 0.0f);
			//Waypoint end = new Waypoint(70.0f, 20.0f);
			
			//Pose start = new Pose(10.0f, 10.0f, 0.0f);
			//Waypoint end = new Waypoint(33.02f, 139.0f);
			
			
			
			Pose start = new Pose(86.0f, 0.0f, 0.0f);
			Waypoint end = new Waypoint(12.7f, 114f);
			
			Path path = pathPlanner.findRoute(start, end);
			nav.setPath(path);
			nav.singleStep(true);
			
			System.out.println("Following the path");
			while (!nav.getPath().isEmpty()) {
				
				Waypoint wp = nav.getPath().get(0);
				nav.followPath();
				nav.waitForStop();
				System.out.println("Waypoint: (" + Math.round(wp.x) + "," + Math.round(wp.y) + ")");
				
				

				// you can put object detection here, or in another thread/behavior
				// if objected detected: clear the path, stop, and replan with a new LineMap
				// nav.clearPath();
				// nav.stop();
				// break;
	
			}
			System.out.println("Goal Reached");
			rov3r.stop();
			nav.stop();
			
		} catch (DestinationUnreachableException e) {
			System.out.println("Exception");
			
			e.printStackTrace();
		}
		
		goalnavigation = false;
		
	}

	//@Override
	public void suppress() {
		while(goalnavigation) {Thread.yield();
		goalnavigation=false;
		rov3r.stop();
		}
		
		
		
		
	}
	


public LineMap initialize() {
	ArrayList<Line> lines = new ArrayList<>();
	
	/*
	 * lines.add(new Line(0.0f, 0.0f, 114.0f, 0.0f)); lines.add(new Line(114.0f,
	 * 0.0f, 152.0f, 114.0f)); lines.add(new Line(152.0f, 114.0f, 0.0f, 152.0f));
	 * lines.add(new Line(0.0f, 152.0f, 0.0f, 0.0f));
	 */
	
	lines.add(new Line(0.0f, 0.0f, 86.0f, 0.0f));
	lines.add(new Line(86.0f, 0.0f, 114.0f, 86.0f));
	lines.add(new Line(114.0f, 86.0f, 0.0f, 114.0f));
	lines.add(new Line(0.0f, 114.0f, 0.0f, 0.0f));
	
	/*
	 * lines.add(new Line(20.0f, 0.0f, 20.0f, 20.0f)); lines.add(new Line(20.0f,
	 * 20.0f, 50.0f, 20.0f)); lines.add(new Line(50.0f, 20.0f, 50.0f, 70.0f));
	 * lines.add(new Line(50.0f, 50.0f, 65.0f, 50.0f)); lines.add(new Line(0.0f,
	 * 70.0f, 25.0f, 70.0f));
	 */
	
	
	/*
	 * lines.add(new Line(20.0f, 0.0f, 20.0f, 20.0f)); lines.add(new Line(20.0f,
	 * 20.0f, 50.0f, 20.0f)); lines.add(new Line(50.0f, 20.0f, 50.0f, 70.0f));
	 * lines.add(new Line(50.0f, 50.0f, 65.0f, 50.0f)); lines.add(new Line(0.0f,
	 * 70.0f, 25.0f, 70.0f));
	 */

	/*
	     _________________________
	    |		      s2		  |
	    |                         |
	    |______   s1              |
	    |             |           |
	    |             |___    s3  |
	    |  s          |           |
	    |             |           |
	    |     ________|    d      |
	    |    |                    |     
	    |s0__|____________________|
	*/
	
	Line[] lineArr = new Line[lines.size()];
	/*
	for(int i = 0; i < lines.size(); i++) {
		lineArr[i] = lines.get(i);
	}*/
	// or combine the lines above:
	lineArr = lines.toArray(lineArr);
	
	//return new LineMap(lineArr, new Rectangle(0.0f, 0.0f , 122.0f, 138.0f));
	return new LineMap(lineArr, new Rectangle(0.0f, 0.0f , 86.0f, 114.0f));
}
}

