import lejos.hardware.port.SensorPort;
import lejos.hardware.sensor.EV3UltrasonicSensor;
import lejos.hardware.sensor.NXTUltrasonicSensor;
import lejos.robotics.SampleProvider;
import lejos.utility.Delay;

public class UltraSonicSensor2 extends Thread {

	NXTUltrasonicSensor us2 = new NXTUltrasonicSensor(SensorPort.S2);
	//private static EV3UltrasonicSensor us1 = new EV3UltrasonicSensor(SensorPort.S1);
	//private static int HALF_SECOND = 500;
	float distanceValue = 0;
	
	UltraSonicSensor2() {
		this.setDaemon(true);
		this.start();
	}

	public void run() {

		SampleProvider sp = us2.getDistanceMode();
		
		
		
		while (true) {

        //final int iteration_threshold = 10;
        //for(int i = 0; i <= iteration_threshold; i++) {

        	float [] sample = new float[sp.sampleSize()];
            sp.fetchSample(sample, 0);
            distanceValue = (float)sample[0]*100;
            System.out.println( "NXT Ultrasonic Sensor Obstacle Detector" + distanceValue);
            
            
		}

			//System.out.println("Iteration: " + i + ", Distance: " + distanceValue);
			//Delay.msDelay(HALF_SECOND*5);

			
       
        
       // Delay.msDelay(HALF_SECOND * 10); us2.close();
        //us2.close();

	}

}