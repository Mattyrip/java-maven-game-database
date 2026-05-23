package java1_2023_vyp0007.archon;

import javafx.scene.image.Image;
import javafx.scene.paint.Color;

public final class Constants {
	
	public static String teamFromCode(int code) {
		if(code == 1) {
			return Constants.Light;
		}
		if(code == 2) {
			return Constants.Dark;			
		}
		else return null;
	}
	
	public static int getTeamCode(String team) {
		if(team.equals(Light)) {
			return lightCode;
		}
		else{
			return darkCode;
		}
	}
	
	public static final Color lightTile = Color.WHITE;
	public static final Color darkTile = Color.BLACK;
	public static final Color neutralTile = Color.PURPLE;
	public static final String Light = "Light";
	public static final String Dark = "Dark";
	public static final int knightCode = 1;
	public static final int archerCode = 2;
	public static final int lightCode = 1;
	public static final int darkCode = 2;
	
	public static final Image KNIGHT_STATIC;
	public static final Image GOBLIN_STATIC;
	public static final Image KNIGHT_PROJECTILE_RIGHT;
	public static final Image KNIGHT_PROJECTILE_LEFT;
	public static final Image ARCHER_STATIC;
	public static final Image CHIMERA_STATIC;
	public static final Image ARROW_LEFT;
	public static final Image ARROW_RIGHT;
	
	
	static{ 
		KNIGHT_STATIC = new Image(Constants.class.getResourceAsStream("knight_static.png"));
		GOBLIN_STATIC = new Image(Constants.class.getResourceAsStream("goblin_static.png"));
		KNIGHT_PROJECTILE_RIGHT = new Image(Constants.class.getResourceAsStream("KnightAttack.png"));
		KNIGHT_PROJECTILE_LEFT = new Image(Constants.class.getResourceAsStream("KnightAttackLeft.png"));
		ARCHER_STATIC = new Image(Constants.class.getResourceAsStream("Archer_Static.png"));
		CHIMERA_STATIC = new Image(Constants.class.getResourceAsStream("Chimera_Static.png"));
		ARROW_LEFT = new Image(Constants.class.getResourceAsStream("arrowLeft.png"));
		ARROW_RIGHT = new Image(Constants.class.getResourceAsStream("arrowRight.png"));
	}

}
