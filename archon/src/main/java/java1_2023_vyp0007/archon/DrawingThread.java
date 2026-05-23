package java1_2023_vyp0007.archon;

import javafx.animation.AnimationTimer;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class DrawingThread extends AnimationTimer{

	private final Canvas canvas;
	
	private final GraphicsContext gc;

	private final Game game;
	
	private double test;
	
	private long lasttime = -1;

	public DrawingThread(Canvas canvas, Game game) {
		this.canvas = canvas;
		this.gc = canvas.getGraphicsContext2D();
		this.game = game;
		test = 0;
	}
	
	@Override
	public void handle(long now) {
		gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
		game.draw(gc);
		if (lasttime > 0) {
			//time are in nanoseconds and method simulate expects seconds
			game.simulate((now - lasttime) / 1e9);
		}
		lasttime = now;
		test += 0.1;
		//gc.setFill(Color.BLUE);
		//gc.fillText(Double.toString(test), 10, 10);
		
		
	}

}
