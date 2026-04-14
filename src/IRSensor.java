import lejos.hardware.Battery;
import lejos.hardware.port.SensorPort;
import lejos.hardware.sensor.EV3IRSensor;
import lejos.utility.Delay;
import lejos.robotics.SampleProvider;

public class IRSensor extends Thread {
	
	  EV3IRSensor ir1 = new EV3IRSensor(SensorPort.S4); 
	  
	  float distance = 0; 
	  
	  IRSensor() {
			this.setDaemon(true);
			this.start();
		}

	
	//private static int HALF_SECOND = 500;

	public void run() { 
		SampleProvider sp = ir1.getDistanceMode(); 
	  //@SuppressWarnings("resource")
	  
	 // int iteration_threshold = 50;
	  while (true)
	  { 
	  float[] sample = new float[sp.sampleSize()]; 
	  sp.fetchSample(sample, 0); 
	  distance = sample[0]; 
	  //System.out.println("IR Sensor Value" + distance );
	  
	  //Delay.msDelay(HALF_SECOND);
	  
	   // delay to avoid rapid sampling of sensor
		/*
		 * try { Thread.sleep(50); } catch (InterruptedException e) {
		 * e.printStackTrace();
		 * 
		 * Thread.yield(); }
		 */
	  
	  }
	  
	  }
	
	}
