package il.ac.tau.cs.software1.pacman;

import il.ac.tau.cs.software1.components.*;

public class PacmanBonusDot extends PacmanBonus {

	public PacmanBonusDot(PacmanGridComponent initialPosition) {
		super(initialPosition);
		this.imageComponent = new ImageComponent("bonus-dot");
		this.bonusScore = 10;
	}

	// The two methods below belong to the Collectible interface (Question 8)

	@Override
	public float getWeight() {
		if (this != null) {
			return 1.0f;
		}
		return 0.f;
	}

	@Override
	public float getPrice() {
		if (this != null) {
			return 12.0f;
		}
		return 0.f;
	}
}
