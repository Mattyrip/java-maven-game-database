package java1_2023_vyp0007.archon;

import javafx.geometry.BoundingBox;
import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

public abstract class Projectile implements DrawableSimulable, Collisionable{
	public Projectile(CombatPawn source, Point2D position, double speed, Point2D direction, double lifespan,
			double size, int demage) {
		super();
		this.source = source;
		this.position = position;
		this.speed = speed;
		this.direction = direction;
		this.lifespan = lifespan;
		this.size = size;
		this.demage = demage;
		//initImage();
	}
	public int getDemage() {
		return demage;
	}
	public CombatPawn getSource() {
		return source;
	}


	public Point2D getDirection() {
		return direction;
	}
	private CombatPawn source;
	private Point2D position;
	private double speed;
	private Point2D direction;
	private Image image;
	private double lifespan;
	private int demage;
	public double getSize() {
		return size;
	}
	private double size;
	public Point2D getPosition() {
		return position;
	}
	ProjectileListener listener;
	@Override 
	public void simulate(double timeDelta) {
		position = position.add(direction.multiply(speed * timeDelta));
		lifespan -= timeDelta;
		if(lifespan < 0) {
			listener.destroySelf(this);
		}
	}

	
	public void setImage(Image image) {
		this.image = image;
	}
	//public abstract void initImage();


	public void setListener(ProjectileListener listener) {
		this.listener = listener;
	}
	
	public void hitTarget() {
		listener.destroySelf(this);
	}
	
	@Override
	public void onHit(Collisionable obj) {
		// TODO Auto-generated method stub
		
	}
	
	@Override
	public boolean intersects(BoundingBox obj) {
		// TODO Auto-generated method stub
		return getBoundingBox().intersects(obj);
	}
	
	
}
