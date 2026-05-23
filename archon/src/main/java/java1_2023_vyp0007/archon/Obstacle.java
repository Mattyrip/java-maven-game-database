package java1_2023_vyp0007.archon;

import javafx.geometry.BoundingBox;
import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Obstacle implements DrawableSimulable, Collisionable{
	
	private int currHealth;
	private int maxHealth = 190;
	private Point2D position;
	private double size;
	private ObstacleListener listener;
	
	

	public Obstacle(Point2D position, double size) {
		super();
		this.position = position;
		this.size = size;
		currHealth = maxHealth;
	}

	@Override
	public BoundingBox getBoundingBox() {
		// TODO Auto-generated method stub
		return new BoundingBox(position.getX(), position.getY(), size, size);
	}

	@Override
	public boolean intersects(BoundingBox obj) {
		// TODO Auto-generated method stub
		return getBoundingBox().intersects(obj);
	}

	@Override
	public void onHit(Collisionable obj) {
		if(obj instanceof Projectile) {
			currHealth -= ((Projectile)obj).getDemage();
			((Projectile)obj).hitTarget();
			if(currHealth < 0) {
				listener.destroySelf(this);
			}
		}
		
	}

	private Color hpColor() {
		double gb = currHealth/(double)(maxHealth);
		return Color.color(1, gb, gb);
	}
	
	public void setListener(ObstacleListener listener) {
		this.listener = listener;
	}

	@Override
	public void draw(GraphicsContext gc) {
		
		
		gc.setFill(hpColor());
		gc.setStroke(Color.GRAY);
		gc.fillRect(position.getX(), position.getY() + (size / 3), size, size / 2);
		gc.fillOval(position.getX(), position.getY(), size, size / 2);
		gc.strokeOval(position.getX(), position.getY(), size, size / 2);
		gc.fillOval(position.getX(), position.getY() + (size / 2), size, size / 2);
		
		//gc.setStroke(Color.GREEN);
		//gc.strokeRect(position.getX(), position.getY(), size, size);
		
	}

	@Override
	public void simulate(double timeDelta) {
		// TODO Auto-generated method stub
		
	}

}
