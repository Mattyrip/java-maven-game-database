package java1_2023_vyp0007.archon;

public interface BoardListener {
	void currentTeamChanged(String team);
	void combatStart(Pawn player1, Pawn player2, Tile tile);
	void onVictory(String winner);
}
