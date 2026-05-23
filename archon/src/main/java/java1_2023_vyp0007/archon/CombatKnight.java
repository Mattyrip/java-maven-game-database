package java1_2023_vyp0007.archon;



import javafx.geometry.BoundingBox;
import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class CombatKnight extends CombatPawn{
	
	private double attackCooldow;
	private double baseAttackCooldow = 0.5;
	
	class atttackListener implements ProjectileListener{

		@Override
		public void destroySelf(Projectile pro) {
			getCombatPawnListener().RemoveAttack(pro);
			
		}
		
	}
	
	class KnightAttack extends Projectile{
		

		public KnightAttack(CombatPawn source, Point2D position, double speed, Point2D direction, double lifespan,
				double size) {
			super(source, position, speed, direction, lifespan, size, 30);
			//attackCooldow = 0;
			// TODO Auto-generated constructor stub
		}

		@Override
		public void draw(GraphicsContext gc) {
			//gc.setFill(Color.GRAY);
			if(super.getDirection().getX() >= 0) {				
				//gc.fillRect(super.getPosition().getX(), super.getPosition().getY(), super.getSize(), super.getSize()/2);
				gc.drawImage(Constants.KNIGHT_PROJECTILE_RIGHT, getPosition().getX(), getPosition().getY(),getSize(),getSize()/2);
			}
			else {
				gc.drawImage(Constants.KNIGHT_PROJECTILE_LEFT, getPosition().getX(), getPosition().getY(),getSize(),getSize()/2);
			}
			
		}

		@Override
		public BoundingBox getBoundingBox() {
			// TODO Auto-generated method stub
			return new BoundingBox(getPosition().getX(), getPosition().getY(), getSize(), getSize()/2);
		}
		
	}

	public CombatKnight(Combat combat, String team) {
		super(combat, team, 100);
		if(team == Constants.Light) {
			super.setStaticImage(Constants.KNIGHT_STATIC);
			super.setName("Knight");
		}
		else {
			super.setStaticImage(Constants.GOBLIN_STATIC);
			super.setName("Goblin");
		}
		attackCooldow = 0;
		// TODO Auto-generated constructor stub
	}
	
	@Override
	public void simulate(double timeDelta) {
		// TODO Auto-generated method stub
		super.simulate(timeDelta);
		if(attackCooldow > 0) {
			attackCooldow -= timeDelta;
		}
		
	}

	@Override
	public void attack() {
		if(attackCooldow <= 0) {
			//System.out.println("ATTACK");
			Projectile atk;
			Point2D facing;
			Point2D position;
			if(super.getFacing() > 0) {
				facing = new Point2D(1,0);
				position = new Point2D(super.getPosition().getX() + super.getSize(), 
						super.getPosition().getY() + (super.getSize() / 3));
			}
			else {
				facing = new Point2D(-1,0);
				position = new Point2D(super.getPosition().getX() - super.getSize(), 
						super.getPosition().getY() + (super.getSize() / 3));
			}			
			atk = new KnightAttack(this, position, 
							0, facing, 0.15, this.getSize());
			atk.setListener(new atttackListener());
			getCombatPawnListener().attacking(atk);
			attackCooldow = baseAttackCooldow;
		}
		
	}
	
	

}
