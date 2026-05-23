package java1_2023_vyp0007.archon;

public class Knight extends Pawn{

	public Knight(int row, int col, Board board, String team) {
		super(row, col, board, team);
		super.setMoves(3);
		if(super.getTeam() == Constants.Light) {
			super.setName("Knight");		
			super.setStaticImage(Constants.KNIGHT_STATIC);
		}
		else {
			super.setName("Goblin");
			super.setStaticImage(Constants.GOBLIN_STATIC);
		}		
	}

	@Override
	public CombatPawn getCombatPawn(Combat combat) {
		// TODO Auto-generated method stub
		return new CombatKnight(combat, getTeam());
	}

	@Override
	public String getType() {
		
		return "Knight";
	}

	@Override
	public int getCode() {
		
		return Constants.knightCode;
	}

	

	
	
	

}
