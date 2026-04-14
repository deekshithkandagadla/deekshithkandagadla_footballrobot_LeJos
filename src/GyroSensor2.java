import lejos.hardware.Battery;
import lejos.hardware.port.SensorPort;
import lejos.hardware.sensor.EV3GyroSensor;
import lejos.robotics.SampleProvider;
import lejos.utility.Delay;

public class GyroSensor2 extends Thread {

	//Robot Configuration
	 EV3GyroSensor gyroSensor = new EV3GyroSensor(SensorPort.S3);
	 SampleProvider gyroSampleProvider = gyroSensor.getAngleMode();
	
	
	GyroSensor2() {
		this.setDaemon(true);
		this.start();
	}
	
	//SampleProvider sp = gyroSensor.getAngleMode();
	//int sampleSize = sp.sampleSize();
	//float Gyrovalue = 0;
	//float[] sample = new float[sampleSize];
	

	//Configuration
	private static int HALF_SECOND = 500;

	public void run() {
		
		//sampleSize = sp.sampleSize();
		//sample = new float[sampleSize];

		
        //Control loop
        //final int iteration_threshold = 20;
       // while(true) {
        	// float[] gyroSample = new float[gyroSampleProvider.sampleSize()];
        	//float [] sample = new float[sp.sampleSize()];
            //sp.fetchSample(sample, 0);
            //Gyrovalue = sample[0];
            

			//System.out.println("Iteration: " + i);
			//System.out.println("Gyro angle: " + Gyrovalue);

            //Delay.msDelay(HALF_SECOND);
        //}

		//System.out.println(Battery.getVoltage());

	}

}