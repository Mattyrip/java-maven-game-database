package java1_2023_vyp0007.archon;




import java1_2023_vyp0007.archon.CombatKnight.KnightAttack;
import java1_2023_vyp0007.archon.CombatKnight.atttackListener;
import javafx.geometry.BoundingBox;
import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;

public class CombatArcher extends CombatPawn {
	private double attackCooldow;
	private double baseAttackCooldow = 1;
	

	class atttackListener implements ProjectileListener{

		@Override
		public void destroySelf(Projectile pro) {
			getCombatPawnListener().RemoveAttack(pro);
			
		}
		
	}
	
	public CombatArcher(Combat combat, String team) {
		super(combat, team, 100);
		if (team == Constants.Light) {
			super.setStaticImage(Constants.ARCHER_STATIC);
			super.setName("Archer");
		} else {
			super.setStaticImage(Constants.CHIMERA_STATIC);
			super.setName("Chimera");
		}
		attackCooldow = 0;

	}

	class Arrow extends Projectile {

		public Arrow(CombatPawn source, Point2D position, double speed, Point2D direction, double lifespan, double size,
				int demage) {
			super(source, position, speed, direction, lifespan, size, demage);
			// TODO Auto-generated constructor stub
		}

		@Override
		public void draw(GraphicsContext gc) {
			if (super.getDirection().getX() >= 0) {
				// gc.fillRect(super.getPosition().getX(), super.getPosition().getY(),
				// super.getSize(), super.getSize()/2);
				gc.drawImage(Constants.ARROW_RIGHT, getPosition().getX(), getPosition().getY(), getSize(),
						getSize() / 2);
			} else {
				gc.drawImage(Constants.ARROW_LEFT, getPosition().getX(), getPosition().getY(), getSize(),
						getSize() / 2);
			}
		}
		
		

		@Override
		public BoundingBox getBoundingBox() {
			return new BoundingBox(getPosition().getX(), getPosition().getY(), getSize(), getSize() / 2);
		}
		
		@Override
		public void simulate(double timeDelta) {			
			super.simulate(timeDelta);
			if(getDirection().getX() < 0) {
				if(getPosition().getX() < 0 - getSize()) {
					listener.destroySelf(this);
				}
			}
			if(getDirection().getX() > 0) {
				if(getPosition().getX() > getCombat().getWidth()) {
					listener.destroySelf(this);
				}
			}
		}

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
		if (attackCooldow <= 0) {
			Projectile atk;
			Point2D facing;
			Point2D position;
			if (super.getFacing() > 0) {
				facing = new Point2D(1, 0);
				position = new Point2D(super.getPosition().getX() + super.getSize(),
						super.getPosition().getY() + (super.getSize() / 3));
			} else {
				facing = new Point2D(-1, 0);
				position = new Point2D(super.getPosition().getX() - super.getSize(),
						super.getPosition().getY() + (super.getSize() / 3));
			}
			// atk = new Arrow(this, position,
			// 0, facing, 0.15, this.getSize() / 2);
			atk = new Arrow(this, position, 500, facing, 50, this.getSize() / 2, 35);
			atk.setListener(new atttackListener());
			getCombatPawnListener().attacking(atk);
			attackCooldow = baseAttackCooldow;

		}
	}
}
