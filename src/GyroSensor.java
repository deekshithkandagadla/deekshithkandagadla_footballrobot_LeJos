import lejos.hardware.Battery;
import lejos.hardware.port.SensorPort;
import lejos.hardware.sensor.EV3GyroSensor;
import lejos.robotics.SampleProvider;
import lejos.utility.Delay;

public class GyroSensor extends Thread {

	//Robot Configuration
	EV3GyroSensor gyroSensor = new EV3GyroSensor(SensorPort.S3);
	int Gyrovalue = 0;
	GyroSensor() {
		this.setDaemon(true);
		this.start();
	}
	

	//Configuration
	private static int HALF_SECOND = 500;

	public void run() {

		SampleProvider sp = gyroSensor.getAngleMode();
		

        //Control loop
        //final int iteration_threshold = 20;
        while(true) {

        	float [] sample = new float[sp.sampleSize()];
            sp.fetchSample(sample, 0);
            Gyrovalue = (int)sample[0];

			//System.out.println("Iteration: " + i);
			//System.out.println("Gyro angle: " + Gyrovalue);

            //Delay.msDelay(HALF_SECOND);
        }

		//System.out.println(Battery.getVoltage());

	}

}