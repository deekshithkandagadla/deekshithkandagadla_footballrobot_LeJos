import lejos.hardware.port.SensorPort;
import lejos.hardware.sensor.EV3UltrasonicSensor;
import lejos.robotics.SampleProvider;

class Ev3UltrasonicSensor extends Thread {
	EV3UltrasonicSensor us1 = new EV3UltrasonicSensor(SensorPort.S2);
	
	// SampleProvider sp = us1.getListenMode();
	float distanceValue = 0;

	// private static NXTUltrasonicSensor us1 = new
	// NXTUltrasonicSensor(SensorPort.S1);
	// private static int HALF_SECOND = 500;

	Ev3UltrasonicSensor() {
		this.setDaemon(true);
		this.start();
	}

	public void run() {
		SampleProvider sp = us1.getDistanceMode();

		while (true) {

			// final int iteration_threshold = 10;
			// for(int i = 0; i <= iteration_threshold; i++) {

			float[] sample = new float[sp.sampleSize()];
			sp.fetchSample(sample, 0);
			distanceValue = (float) sample[0] * 100;

			//System.out.println("EV3 Ultrasonic Sensor Distance " + distanceValue);
			// Delay.msDelay(HALF_SECOND*5);

			// delay to avoid rapid sampling of sensor
			

		}

		// }

		// Delay.msDelay(HALF_SECOND * 10); us1.close();
		// us1.close();

	}
	
	

}