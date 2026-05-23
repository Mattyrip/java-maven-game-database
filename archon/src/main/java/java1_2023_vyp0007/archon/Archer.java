package java1_2023_vyp0007.archon;

public class Archer extends Pawn{

	public Archer(int row, int col, Board board, String team) {
		super(row, col, board, team);
		super.setMoves(4);
		if(super.getTeam() == Constants.Light) {
			super.setName("Archer");		
			super.setStaticImage(Constants.ARCHER_STATIC);
		}
		else {
			super.setName("Chimera");
			super.setStaticImage(Constants.CHIMERA_STATIC);
		}	
	}

	@Override
	public CombatPawn getCombatPawn(Combat combat) {
		return new CombatArcher(combat, getTeam());
	}

	@Override
	public String getType() {
		
		return "Archer";
	}

	@Override
	public int getCode() {
		
		return Constants.archerCode;
	}

}
