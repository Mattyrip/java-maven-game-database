package java1_2023_vyp0007.archon;

public interface GameListener {
	void currentTeamChanged(String team);
	void combatStarted();
	void combatOver();
	void gameFinished(String winner);
}
