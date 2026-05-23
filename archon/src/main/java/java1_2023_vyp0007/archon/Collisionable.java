package java1_2023_vyp0007.archon;

import javafx.geometry.BoundingBox;

public interface Collisionable {
	BoundingBox getBoundingBox();
	boolean intersects(BoundingBox obj);
	void onHit(Collisionable obj);
}
