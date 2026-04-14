import lejos.hardware.port.SensorPort;
import lejos.hardware.sensor.EV3ColorSensor;
import lejos.robotics.SampleProvider;
import lejos.utility.Delay;

public class ColorSensorRGBMode extends Thread {
	EV3ColorSensor color1 = new EV3ColorSensor(SensorPort.S1);
	
	ColorSensorRGBMode(){
		this.setDaemon(true);
		this.start();
	}

	
	SampleProvider sp = color1.getRedMode();
	int sampleSize = sp.sampleSize();
	float[] sample = new float[sampleSize];
	
	
	
	
	public void run() {
		 while (true) 
		  {
		  sp.fetchSample(sample, 0); 
		  float redValue = (float)sample[0];
		  float greenValue = (float)sample[1];
		  float blueValue = (float)sample[2];
		  float colorTotal = redValue+greenValue+blueValue;
		  float redRatio = redValue/colorTotal;
		  float greenRatio = greenValue/colorTotal;
		  float blueRatio = greenValue/colorTotal;
		  
		  
		  System.out.println("N="  + " Sample={R}" +(float)sample[0]);
		  System.out.println("N=" + " Sample={G}" + (float)sample[1]); 
		 System.out.println("N=" + " Sample={B}" + (float)sample[2]);
		 
		  
		 // Delay.msDelay(HALF_SECOND*10); }
		 
       color1.close();
	
			
	
	

  // Delay.msDelay(HALF_SECOND*10);
}
}

}
