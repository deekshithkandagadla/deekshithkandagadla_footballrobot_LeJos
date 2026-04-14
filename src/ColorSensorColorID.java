import lejos.hardware.port.SensorPort;
import lejos.hardware.sensor.EV3ColorSensor;
import lejos.robotics.SampleProvider;

public class ColorSensorColorID extends Thread {
	EV3ColorSensor color1 = new EV3ColorSensor(SensorPort.S1);
	
	ColorSensorColorID(){
		this.setDaemon(true);
		this.start();
	}

	
	SampleProvider sp = color1.getRedMode();
	int sampleSize = sp.sampleSize();
	float[] sample = new float[sampleSize];
	int colorID;
	
	public void run() {
		  
        //Color ID
		//System.out.println("Color ID Mode");
		sp = color1.getColorIDMode();
		

		sampleSize = sp.sampleSize();
		sample = new float[sampleSize];

		while (true) {

// Takes some samples and prints them
//for (int i = 0; i < 10; i++) {
			sp.fetchSample(sample, 0);
	//System.out.println("N=" + i + " Sample={}" +  (int)sample[0]);
			colorID=(int)sample[0];
	
			//System.out.println("Color ID is " + (int)sample[0]);
	
			
	
	

  // Delay.msDelay(HALF_SECOND*10);
}
}

}
