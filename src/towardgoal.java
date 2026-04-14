import lejos.hardware.sensor.EV3GyroSensor;
import lejos.hardware.port.MotorPort;
import lejos.hardware.port.SensorPort;
import lejos.robotics.SampleProvider;
import lejos.utility.Delay;
import lejos.hardware.motor.EV3LargeRegulatedMotor;
import lejos.hardware.sensor.EV3UltrasonicSensor;


public class towardgoal {
    public static void main(String[] args) {
        EV3LargeRegulatedMotor leftMotor = new EV3LargeRegulatedMotor(MotorPort.A);
        EV3LargeRegulatedMotor rightMotor = new EV3LargeRegulatedMotor(MotorPort.B);
//       

        EV3GyroSensor gyroSensor = new EV3GyroSensor(SensorPort.S3);
        SampleProvider gyroSampleProvider = gyroSensor.getAngleMode();

        EV3UltrasonicSensor ultrasonicSensor = new EV3UltrasonicSensor(SensorPort.S2);
        SampleProvider ultrasonicSampleProvider = ultrasonicSensor.getDistanceMode();

        
        float[] gyroSample = new float[gyroSampleProvider.sampleSize()];
        float[] ultrasonicSample = new float[ultrasonicSampleProvider.sampleSize()];


        // Set rotation speed
        int rotationSpeed = 50;  // Adjust the speed as needed
//        leftMotor.setSpeed(rotationSpeed);
//        rightMotor.setSpeed(rotationSpeed);
//        leftMotor.forward();
//        rightMotor.backward();
//        Delay.msDelay(3000);
//        leftMotor.stop(true);
//        rightMotor.stop();

        // Start rotating the robot
        leftMotor.setSpeed(rotationSpeed);
        rightMotor.setSpeed(rotationSpeed);
        leftMotor.forward();
        rightMotor.backward();
       

        // Rotate until gyro angle is close to 0
        while (true) {
            gyroSampleProvider.fetchSample(gyroSample, 0);
            float angle = gyroSample[0];

            // Normalize angle to be within 0 to 360 degrees
            float normalizedAngle = (angle % 360 + 360) % 360;

            System.out.println("Gyro Angle: " + normalizedAngle);

            // Check if the gyro angle is close to 0
            if (Math.abs(normalizedAngle) <= 91&& Math.abs(normalizedAngle) >= 88) {
                System.out.println("Gyro Angle close to 0. Stopping rotation.");
                leftMotor.stop(true);
                rightMotor.stop();
                break;
            }

            try {
                Thread.sleep(50);  
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        while (true) {
            ultrasonicSampleProvider.fetchSample(ultrasonicSample, 0);
            float distance = ultrasonicSample[0] * 100; // Convert to centimeters

            System.out.println("Ultrasonic Distance: " + distance + " cm");

            if (distance <= 30) {
                System.out.println("Distance less than 15 cm. Stopping movement.");
                leftMotor.stop(true);
                rightMotor.stop();
                break;
            }

            // Move straight
            leftMotor.forward();
            rightMotor.forward();
        }
        
        while (true) {
            gyroSampleProvider.fetchSample(gyroSample, 0);
            float angle = gyroSample[0];

            // Normalize angle to be within 0 to 360 degrees
            float normalizedAngle = (angle % 360 + 360) % 360;

            System.out.println("Gyro Angle: " + normalizedAngle);

            // Check if the gyro angle is close to 0
            if (Math.abs(normalizedAngle) <= 6.0) {
                System.out.println("Gyro Angle close to 0. Stopping rotation.");
                leftMotor.stop(true);
                rightMotor.stop();
                break;
            }

            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            
            leftMotor.backward();
            rightMotor.forward();
        }
       
        
        while (true) {
            ultrasonicSampleProvider.fetchSample(ultrasonicSample, 0);
            float distance = ultrasonicSample[0] * 100; // Convert to centimeters

            System.out.println("Ultrasonic Distance: " + distance + " cm");

            if (distance <= 32.6) {
                System.out.println("Distance greater than 33 cm. Stopping forward movement.");
                leftMotor.stop(true);
                rightMotor.stop();
                break;
            }

            // Move forward
            leftMotor.forward();
            rightMotor.forward();
        }

        
        ultrasonicSensor.close();
        gyroSensor.close();
        leftMotor.close();
        rightMotor.close();
    }
}
