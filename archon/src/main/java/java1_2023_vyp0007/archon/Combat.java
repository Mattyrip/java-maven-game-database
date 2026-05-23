package java1_2023_vyp0007.archon;

import java.util.ArrayList;

import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Combat extends Gamemode {
	
	
	class MyObstacleListener implements ObstacleListener{

		@Override
		public void destroySelf(Obstacle obs) {
			removeObject(obs);
			
		}
		
	}

	class LightPawnListener implements CombatPawnListener {

		@Override
		public void died() {
			// TODO Auto-generated method stub
			ArrayList<Pawn> died = new ArrayList<Pawn>();
			died.add(lightPawn);

			if (darkCombatPawn.getCurrentHealth() > 0) {
				listener.onWin(darkPawn, died, tile.getRow(), tile.getCol() );
			} else {
				died.add(darkPawn);
				listener.onWin(null, died, tile.getRow(), tile.getCol());
			}

		}

		@Override
		public void attacking(Projectile pro) {
			objects.add(pro);

		}

		@Override
		public void RemoveAttack(Projectile pro) {
			removeObject(pro);

		}

	}

	class DarkPawnListener implements CombatPawnListener {

		@Override
		public void died() {
			// TODO Auto-generated method stub
			ArrayList<Pawn> died = new ArrayList<Pawn>();
			died.add(darkPawn);

			if (lightCombatPawn.getCurrentHealth() > 0) {
				listener.onWin(lightPawn, died, tile.getRow(), tile.getCol());
			} else {
				died.add(lightPawn);
				listener.onWin(null, died, tile.getRow(), tile.getCol());
			}

		}

		@Override
		public void attacking(Projectile pro) {
			objects.add(pro);

		}

		@Override
		public void RemoveAttack(Projectile pro) {
			removeObject(pro);

		}

	}

	public Combat(Pawn player1pawn, Pawn player2pawn, Tile tile, double width, double height) {
		super();
		if (player1pawn.getTeam() == Constants.Light) {
			this.lightPawn = player1pawn;
			this.darkPawn = player2pawn;
		} else {
			this.lightPawn = player2pawn;
			this.darkPawn = player1pawn;
		}
		this.tile = tile;
		this.width = width;
		this.height = height;

		lightCombatPawn = lightPawn.getCombatPawn(this);
		darkCombatPawn = darkPawn.getCombatPawn(this);
		lightCombatPawn.setCombatPawnListener(new LightPawnListener());
		darkCombatPawn.setCombatPawnListener(new DarkPawnListener());

		super.objects.add(lightCombatPawn);
		super.objects.add(darkCombatPawn);
		
		initObstacles();

	}
	
	private void initObstacles() {
		ArrayList<Obstacle> obstacles = new ArrayList<Obstacle>();
		obstacles.add(new Obstacle(new Point2D(width / 2, 0), 60));
		obstacles.add(new Obstacle(new Point2D(width / 2, 80), 60));
		obstacles.add(new Obstacle(new Point2D(width / 2, 160), 60));
		obstacles.add(new Obstacle(new Point2D(width / 2, 220), 60));
		obstacles.add(new Obstacle(new Point2D(width / 2 + 150, 80), 60));
		obstacles.add(new Obstacle(new Point2D(width / 2 - 200, 80), 60));
		obstacles.add(new Obstacle(new Point2D(width / 2, height - 80), 60));
		obstacles.add(new Obstacle(new Point2D(width / 2 + 80, height - 80), 60));
		obstacles.add(new Obstacle(new Point2D(width / 2 - 100, height - 80), 60));
		for(Obstacle obs : obstacles) {
			obs.setListener(new MyObstacleListener());
			objects.add(obs);
		}
	}

	@Override
	public void draw(GraphicsContext gc) {
		// TODO Auto-generated method stub
		super.draw(gc);
		if (lightCombatPawn != null) {
			gc.setFill(Color.GOLD);
			gc.fillRect(0, height - lightCombatPawn.getCurrentHealth() * 3, 10, height);
		}
		if (darkCombatPawn != null) {
			gc.setFill(Color.PURPLE);
			gc.fillRect(width - 10, height - darkCombatPawn.getCurrentHealth() * 3, width - 10, height);
		}
	}

	Pawn lightPawn;
	Pawn darkPawn;
	CombatPawn lightCombatPawn;
	CombatPawn darkCombatPawn;
	Tile tile;

	private CombatListener listener;

	public void setListener(CombatListener listener) {
		this.listener = listener;
	}

	private double width;
	private double height;

	@Override
	public void screenClicked(double x, double y) {
		// TODO Auto-generated method stub

	}

	@Override
	public void downClicked() {
		// player1CombatPawn.down();

	}

	@Override
	public void leftClicked() {
		// player1CombatPawn.left();

	}

	public double getWidth() {
		return width;
	}

	public double getHeight() {
		return height;
	}

	public Tile getTile() {
		return tile;
	}

	@Override
	public void rightClicked() {
		// TODO Auto-generated method stub

	}

	@Override
	public void upClicked() {
		// TODO Auto-generated method stub

	}

	@Override
	public void stopClicked() {
		lightCombatPawn.attack();

	}

	@Override
	public void downPressed() {
		lightCombatPawn.down();

	}

	@Override
	public void upPressed() {
		lightCombatPawn.up();

	}

	@Override
	public void leftPressed() {
		lightCombatPawn.left();

	}

	@Override
	public void rightPressed() {
		lightCombatPawn.right();

	}

	@Override
	public void horizontalReleased() {
		lightCombatPawn.stopHorizontal();

	}

	@Override
	public void verticalReleased() {
		lightCombatPawn.stopVertical();

	}

	@Override
	public void stopClicked2() {
		darkCombatPawn.attack();
		
	}

	@Override
	public void downPressed2() {
		darkCombatPawn.down();
		
	}

	@Override
	public void upPressed2() {
		darkCombatPawn.up();
		
	}

	@Override
	public void leftPressed2() {
		darkCombatPawn.left();
		
	}

	@Override
	public void rightPressed2() {
		darkCombatPawn.right();
		
	}

	@Override
	public void horizontalReleased2() {
		darkCombatPawn.stopHorizontal();
		
	}

	@Override
	public void verticalReleased2() {
		darkCombatPawn.stopVertical();
		
	}

}
