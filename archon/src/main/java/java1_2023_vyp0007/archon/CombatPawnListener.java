package java1_2023_vyp0007.archon;

public interface CombatPawnListener {
	public void died();
	public void attacking(Projectile pro);
	public void RemoveAttack(Projectile pro);
}
