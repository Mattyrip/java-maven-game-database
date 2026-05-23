package java1_2023_vyp0007.archon;

public class EmptyPawnListener implements PawnListener{

	@Override
	public void turnOver() {
		// TODO Auto-generated method stub
		System.out.println("tunr over");
	}

	@Override
	public void combat(Pawn player1, Pawn player2, Tile tile) {
		System.out.println(player1.getName() + " vs " + player2.getName());
		
	}

}
