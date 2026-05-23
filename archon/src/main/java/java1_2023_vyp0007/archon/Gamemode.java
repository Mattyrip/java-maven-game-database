package java1_2023_vyp0007.archon;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public abstract class Gamemode {
	
	protected ArrayList<DrawableSimulable> objects;
	private ArrayList<DrawableSimulable> toRemove;
	
	public Gamemode() {
		super();
		objects = new ArrayList<DrawableSimulable>();
		toRemove = new ArrayList<DrawableSimulable>();
	}
	
	public void draw(GraphicsContext gc) {
		gc.setFill(Color.BLACK);
		gc.fillRect(0, 0, gc.getCanvas().getWidth(), gc.getCanvas().getHeight());
		for(DrawableSimulable obj : objects) {
			if(obj != null) {
				obj.draw(gc);
				}
		}
		//.setFill(Color.RED);
		//gc.fillRect(0, 0, 100, 200);
	}
	public void simulate(double timeDelta) {
		for(DrawableSimulable obj : objects) {
			if(obj != null) {
				obj.simulate(timeDelta);
				if(obj instanceof Collisionable) {
					for(DrawableSimulable obj2 : objects) {
						if(obj2 instanceof Collisionable) {
							if(((Collisionable)obj).intersects(((Collisionable)obj2).getBoundingBox())) {
								((Collisionable) obj).onHit((Collisionable)obj2);
							}
						}
					}
				}
			}
		}
		objects.removeAll(toRemove);
		toRemove.clear();
	}
	
	public void removeObject(DrawableSimulable obj) {
		toRemove.add(obj);
	}
	
	public abstract void screenClicked(double x, double y);
	
	public abstract void downClicked();
	
	public abstract void leftClicked();

	public abstract void rightClicked();

	public abstract void upClicked();

	public abstract void stopClicked();
	
	public abstract void stopClicked2();
	
	public abstract void downPressed();
	
	public abstract void downPressed2();
	
	public abstract void upPressed();
	
	public abstract void upPressed2();
	
	public abstract void leftPressed();
	
	public abstract void leftPressed2();
	
	public abstract void rightPressed();
	
	public abstract void rightPressed2();
	
	public abstract void horizontalReleased();
	
	public abstract void horizontalReleased2();
	
	public abstract void verticalReleased();
	
	public abstract void verticalReleased2();
	
	
	
	
}
