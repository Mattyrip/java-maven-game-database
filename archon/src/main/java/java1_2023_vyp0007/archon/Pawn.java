package java1_2023_vyp0007.archon;

import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class Pawn implements DrawableSimulable {
	
	public abstract int getCode();

	private static final Logger logger = LogManager.getLogger("PawnLogger");

	public Pawn(int row, int col, Board board, String team) {
		super();
		this.row = row;
		this.col = col;
		this.board = board;
		double size = board.getHeight() / board.getRows();
		position = new Point2D(size * col, size * row);
		destination = position;
		movesLeft = 0;
		this.team = team;
		listener = new EmptyPawnListener();
		direction = new Point2D(0, 0);
		
	}

	private String name;
	private String team;
	protected int moves;
	private int movesLeft;
	private int row;
	private int col;
	private Point2D position;
	private Point2D direction;
	private Point2D destination;
	private double speed = 120;
	private PawnListener listener;
	private Image staticImage;
	//private CombatPawn combatPawn;
	
	
	

	public abstract CombatPawn getCombatPawn(Combat combat);

	/*public void setCombatPawn(CombatPawn combatPawn) {
		this.combatPawn = combatPawn;
	}*/

	private void setDestination() {
		double size = board.getHeight() / board.getRows();
		destination = new Point2D(size * col, size * row);
	}

	Board board;

	@Override
	public void draw(GraphicsContext gc) {
		double size = gc.getCanvas().getHeight() / board.getRows();
		// TODO replace with image
		//gc.setFill(Color.YELLOW);
		if(movesLeft != 0) {
			gc.setStroke(Color.BLUE);
			gc.strokeRect(destination.getX(), destination.getY(), size, size);
		}
		gc.drawImage(staticImage, position.getX(), position.getY(), size, size);
		
		
		// gc.setFill(Color.RED);
		// gc.fillText(destination.toString(), position.getX(), position.getY());
	}

	@Override
	public void simulate(double timeDelta) {
		if (position != destination) {
			if (position.distance(destination) < timeDelta * speed) {
				position = destination;
			} else {
				setDirection();
				position = position.add(direction.multiply(timeDelta * speed));
			}
		}
	}

	public void up() {
		moveTo(row - 1, col);

	}

	public void down() {
		moveTo(row + 1, col);

	}

	public void left() {
		moveTo(row, col - 1);
	}

	public void right() {
		moveTo(row, col + 1);
	}

	private void moveTo(int row, int col) {
		if (canMove(row, col)) {
			logger.info("Pawn " + this.toString()+ " Moving to " + row + ", " + col);
			movesLeft -= 1;
			int oldRow = this.row;
			int oldCol = this.col;
			this.row = row;
			this.col = col;
			setDestination();
			board.getPawns()[oldRow][oldCol] = null;
			// if battle

			if (board.getPawns()[row][col] != null) {
				
				listener.combat(this, board.getPawns()[row][col], board.getTiles()[row][col]);
				listener.turnOver();
				movesLeft = 0;
			} else {
				board.getPawns()[row][col] = this;
				if (movesLeft <= 0) {
					listener.turnOver();
				}
			}
			//System.out.println("New position: " + row + "," + col + "\n" + "Pawn at old position: "
				//	+ board.getPawns()[oldRow][oldCol] + "Pawn at new position: " + board.getPawns()[row][col]);
			// else set board as board pawn on coords
		}
		else{
			logger.info("move is not possible");
		}
	}

	public void endMove() {
		movesLeft = 0;
		listener.turnOver();
	}

	private void setDirection() {
		double y = 0.0;
		double x = 0.0;
		if (position != destination) {
			// x direction
			if (position.getX() > destination.getX()) {
				x = -1;
			} else if (position.getX() < destination.getX()) {
				x = 1;
			} else {
				x = 0;
			}
			// y direction
			if (position.getY() > destination.getY()) {
				y = -1;
			} else if (position.getY() < destination.getY()) {
				y = 1;
			} else {
				y = 0;
			}
		}
		direction = new Point2D(x, y);
	}

	public abstract String getType();
	
	public void resetMoves() {
		movesLeft = moves;
	}

	private boolean canMove(int row, int col) {
		if (row < 0 || col < 0 || row > board.getRows() - 1 || col > board.getCols() - 1) {
			return false;
		} else if (board.getPawns()[row][col] != null) {
			if (board.getPawns()[row][col].getTeam() == team) {
				return false;
			}
		}

		return true;
	}

	public String getTeam() {
		return team;
	}

	public void select() {
		resetMoves();
	}

	public int getMoves() {
		return moves;
	}

	public void setMoves(int moves) {
		this.moves = moves;
	}

	public int getMovesLeft() {
		return movesLeft;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setListener(PawnListener listener) {
		this.listener = listener;
	}

	public Image getStaticImage() {
		return staticImage;
	}

	public void setStaticImage(Image staticImage) {
		this.staticImage = staticImage;
	}

}
