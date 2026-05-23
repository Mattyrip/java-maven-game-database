package java1_2023_vyp0007.archon;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Tile implements DrawableSimulable {

	public Tile(int row, int col, String color, boolean pointOfPower, Board board) {
		super();
		this.row = row;
		this.col = col;
		
		this.color = color;
		this.pointOfPower = pointOfPower;
		this.board = board;
		powerSize = 15;
		powerGrow = 1;
	}

	public int getRow() {
		return row;
	}

	public int getCol() {
		return col;
	}

	private int row;
	private int col;
	private String color;
	private boolean pointOfPower;
	private Board board;
	private double powerSize;
	private double powerGrow;
	

	@Override
	public void draw(GraphicsContext gc) {
		double size = gc.getCanvas().getHeight() / board.getRows();
		if(color == "Light") {
			gc.setFill(Constants.lightTile);
		}
		else if(color == "Dark"){
			gc.setFill(Constants.darkTile);
		}
		else {
			gc.setFill(Constants.neutralTile);
		}
		gc.fillRect(size*col, size * row, size, size);		
		if(pointOfPower) {
			drawPower(size, gc);
		}
	}

	@Override
	public void simulate(double timeDelta) {
		// TODO Auto-generated method stub
		if(powerSize < 0) {
			powerSize = 0;
			powerGrow = 20;
		}
		if(powerSize > 15) {
			powerSize = 15;
			powerGrow = -(20);
		}
		powerSize += timeDelta*powerGrow;
	}
	
	public void setPower(boolean power) {
		pointOfPower = power;
	}
	
	public boolean isPointOfPower() {
		return pointOfPower;
	}
	
	private void drawPower(double size, GraphicsContext gc) {
		double scale = size/100 * powerSize;
		gc.setFill(Color.AQUAMARINE);
		gc.fillOval(size*col + scale, size * row + scale, size - scale * 2, size - scale * 2);
		//gc.fillOval(size*col, size * row, size, size);	
		//gc.fillText(Double.toString(scale), size * col, size * row);
	}

	public String getColor() {
		return color;
	}

}
