package java1_2023_vyp0007.archon;

import javafx.scene.canvas.GraphicsContext;

public interface DrawableSimulable {
	public void draw(GraphicsContext gc);
	public void simulate(double timeDelta);
}
