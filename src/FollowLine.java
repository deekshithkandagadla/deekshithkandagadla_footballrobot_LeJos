import lejos.hardware.sensor.EV3ColorSensor;
import lejos.hardware.port.SensorPort;
import lejos.robotics.SampleProvider;
import lejos.robotics.subsumption.Behavior;
import lejos.hardware.BrickFinder;
import lejos.hardware.motor.Motor;
import lejos.utility.Delay;

public class FollowLine extends Thread  {
	
	FollowLine() {
		this.setDaemon(true);
		this.start();
	}

	public void run() {

        EV3ColorSensor colorSensor = new EV3ColorSensor(BrickFinder.getDefault().getPort("S4"));

        SampleProvider colorProvider = colorSensor.getColorIDMode();

//        EV3GyroSensor angleReader = new EV3GyroSensor (BrickFinder.getDefault().getPort("S1"));

//        SampleProvider gyroProvider = angleReader.getAngleMode();
        
        



        // Create an array to store color samples

        float[] sample = new float[colorProvider.sampleSize()];

//        float[] sample1 = new float[angleReader.sampleSize()];

        // Infinite loop to keep the robot running

        while (true) {

            // Fetch the color sample from the sensor

            colorProvider.fetchSample(sample, 0);

            // Check if the detected color is blue (color ID for blue might vary based on your sensor)
            // Change The Color ID for different color ex: 0 is red

            if (sample[0] == 2) { 

                // Move forward if the color is blue

            	Motor.A.setSpeed(100);

            	Motor.B.setSpeed(100);

                Motor.A.forward();

                Motor.B.forward();

            } else {

                // Stop the motors if the color is not blue

                Motor.A.stop();

                Motor.B.stop();



                // Make a small turn to the left to correct the course (adjust the rotation angles if necessary)

                Motor.A.rotate(-3);

                Motor.B.rotate(3);

            }

        }

    }
	
	/*
	 * @Override public boolean takeControl() { return true;
	 * 
	 * }
	 * 
	 * @Override public void action() {
	 * 
	 * }
	 * 
	 * @Override public void suppress () {}
	 */
	
	

}