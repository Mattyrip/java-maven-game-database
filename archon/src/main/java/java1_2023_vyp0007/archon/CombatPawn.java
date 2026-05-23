package java1_2023_vyp0007.archon;

import javafx.geometry.BoundingBox;
import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public abstract class CombatPawn implements DrawableSimulable, Collisionable {

	public Combat getCombat() {
		return combat;
	}

	public CombatPawn(Combat combat, String team, int defaultHealth) {
		super();
		this.combat = combat;
		this.team = team;
		this.defaultHealth = defaultHealth;
		size = combat.getHeight() / 10;
		if (team == Constants.Light) {
			position = new Point2D(20, combat.getHeight() / 2);
		} else {
			position = new Point2D(combat.getWidth() - 20 - size, combat.getHeight() / 2);
		}
		currentHealth = defaultHealth;
		if (team == combat.getTile().getColor()) {
			currentHealth += 30;
		}
		this.direction = new Point2D(0, 0);
		facing = 1;
		lastTimeDelta = 0;
	}

	public int getCurrentHealth() {
		return currentHealth;
	}

	public void setCurrentHealth(int currentHealth) {
		this.currentHealth = currentHealth;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	private int facing;
	private double size;
	private Combat combat;
	private String name;
	private String team;
	private Point2D position;
	private Point2D direction;
	private double speed = 150;
	private Image staticImage;
	private double lastTimeDelta;
	private int defaultHealth;

	public int getDefaultHealth() {
		return defaultHealth;
	}

	public double getSize() {
		return size;
	}

	public Point2D getPosition() {
		return position;
	}

	public void setDefaultHealth(int defaultHealth) {
		this.defaultHealth = defaultHealth;
	}

	public CombatPawnListener getCombatPawnListener() {
		return combatPawnListener;
	}

	private int currentHealth;
	private CombatPawnListener combatPawnListener;

	public void setCombatPawnListener(CombatPawnListener combatPawnListener) {
		this.combatPawnListener = combatPawnListener;
	}

	@Override
	public void simulate(double timeDelta) {
		position = position.add(direction.multiply(speed * timeDelta));
		lastTimeDelta = timeDelta;
		if(position.getX() < 0 || (position.getX() + size) > combat.getWidth() 
				|| position.getY() < 0 || (position.getY() + size) > combat.getHeight()) {
			bounceBack();
		}
	}

	@Override
	public void draw(GraphicsContext gc) {
		gc.drawImage(staticImage, position.getX(), position.getY(), size, size);
	}

	public void takeDmg(int dmg) {
		currentHealth -= dmg;
		if (currentHealth < 0) {
			combatPawnListener.died();
		}
	}

	public Image getStaticImage() {
		return staticImage;
	}

	public void setStaticImage(Image staticImage) {
		this.staticImage = staticImage;
	}

	public void up() {
		direction = new Point2D(direction.getX(), -1);
	}

	public void down() {
		direction = new Point2D(direction.getX(), 1);
	}

	public void stopVertical() {
		direction = new Point2D(direction.getX(), 0);
	}

	public int getFacing() {
		return facing;
	}

	public void right() {
		direction = new Point2D(1, direction.getY());
		facing = 1;
	}

	public void left() {
		direction = new Point2D(-1, direction.getY());
		facing = -1;
	}

	public void stopHorizontal() {
		direction = new Point2D(0, direction.getY());
	}

	public abstract void attack();

	@Override
	public BoundingBox getBoundingBox() {

		return new BoundingBox(position.getX(), position.getY(), size, size);
	}

	@Override
	public void onHit(Collisionable obj) {
		if (obj instanceof CombatPawn || obj instanceof Obstacle) {
			if (obj != this) {
				bounceBack();
			}
		}
		if (obj instanceof Projectile) {
			if (((Projectile) obj).getSource() != this) {
				dmgTaken(((Projectile) obj).getDemage());
				((Projectile) obj).hitTarget();
				//System.out.println(this + " hit by " + obj);
			}
		}

	}

	@Override
	public boolean intersects(BoundingBox obj) {
		// TODO Auto-generated method stub
		return getBoundingBox().intersects(obj);
	}

	private void bounceBack() {
		position = position.add(direction.multiply(speed * lastTimeDelta * (-1)));
	}

	private void dmgTaken(int dmg) {
		currentHealth -= dmg;
		if (currentHealth <= 0) {
			combatPawnListener.died();
		}
	}

}
