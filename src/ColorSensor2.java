import lejos.hardware.port.SensorPort;
import lejos.hardware.sensor.EV3ColorSensor;
import lejos.robotics.SampleProvider;
import lejos.utility.Delay;

public class ColorSensor2 extends Thread {

	//Robot Configuration
	EV3ColorSensor color1 = new EV3ColorSensor(SensorPort.S1);

	//Configuration
	private static int HALF_SECOND = 500;
	SampleProvider sp = color1.getRedMode();
	int sampleSize = sp.sampleSize();
	float[] sample = new float[sampleSize];

	public int ColorRedMode() {
				
		//Red Mode 
		System.out.println("Switching to Red Mode");
		  
		  // Takes some samples and prints them 
		while (true) {
		//for (int i = 0; i < 10; i++) {
		  sp.fetchSample(sample, 0); 
		 // System.out.println("N=" + i + " Sample=" +(float)sample[0]);
		  return (int)sample[0];
		  
		  //Delay.msDelay(HALF_SECOND); 
		  }
		
		}
	
	public int ColorIDMode() {
		  
		         //Color ID
		System.out.println("Switching to Color ID Mode");
		sp = color1.getColorIDMode();

		sampleSize = sp.sampleSize();
		sample = new float[sampleSize];
		
		while (true) {

        // Takes some samples and prints them
        //for (int i = 0; i < 10; i++) {
        	sp.fetchSample(sample, 0);
			//System.out.println("N=" + i + " Sample={}" +  (int)sample[0]);
        	
        	System.out.println("Color ID is " + (int)sample[0]);
        	
        	return (int)sample[0];
        	
        	

           // Delay.msDelay(HALF_SECOND*10);
        }
		}
        
        

	public void ColorAmbientMode() {
		 //Ambient Mode System.out.println("Switching to Ambient Mode"); sp =
		  color1.getAmbientMode();
		  
		  sampleSize = sp.sampleSize(); 
		  sample = new float[sampleSize];
		  
		  // Takes some samples and prints them 
		  for (int i = 0; i < 10; i++) {
		  sp.fetchSample(sample, 0); System.out.println("N=" + i + " Sample={}" +
		  (int)sample[0]);
		  
		  Delay.msDelay(HALF_SECOND); 
		  }
	}
		 		
	
	public void ColorRGBMode() {
			//RGB
		  System.out.println("Switching to RGB Mode"); sp = color1.getRGBMode();
		  
		  sampleSize = sp.sampleSize(); 
		  sample = new float[sampleSize];
		  
		  // Takes some samples and prints them 
		  for (int i = 0; i < 10; i++) 
		  {
		  sp.fetchSample(sample, 0); 
		  System.out.println("N=" + i + " Sample={R}" +
		  (float)sample[0]);
		  System.out.println("N=" + i + " Sample={G}" +
		  (float)sample[1]); 
		  System.out.println("N=" + i + " Sample={B}" +
		  (float)sample[2]);
		  
		  Delay.msDelay(HALF_SECOND*10); }
		 
        color1.close();
	}
	
}