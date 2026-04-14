package lejos.robotics.objectdetection;

public class MyMap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int fieldWidth = 120;  // in centimeters
		int fieldHeight = 150; // in centimeters

		// Calculate grid cell size (adjust as needed)
		int cellSize = 5; // 5 cm cell size, for example

		// Calculate number of cells in each dimension
		int numCellsWidth = fieldWidth / cellSize;
		int numCellsHeight = fieldHeight / cellSize;

		// Create a grid to represent the field
		int[][] fieldGrid = new int[numCellsWidth][numCellsHeight];


	}

}
