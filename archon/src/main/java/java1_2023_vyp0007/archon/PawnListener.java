package java1_2023_vyp0007.archon;

public interface PawnListener {
	void turnOver();
	void combat(Pawn player1, Pawn player2, Tile tile);
}
