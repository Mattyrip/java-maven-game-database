package java1_2023_vyp0007.archon;

import java.util.ArrayList;

public interface CombatListener {
	void onWin(Pawn winner, ArrayList<Pawn> died,int row, int col);
}
