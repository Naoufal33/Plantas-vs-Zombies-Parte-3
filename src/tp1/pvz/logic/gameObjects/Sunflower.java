package tp1.pvz.logic.gameObjects;

import tp1.pvz.logic.GameWorld;
import tp1.pvz.logic.Position;
import tp1.pvz.view.Messages;

public class Sunflower extends Plant {

	private static final int COST = 20;
	private static final int DAMAGE = 0;
	private static final int INITIAL_HEALTH = 1;
	private static final int COOLDOWN = 3;

	private int cyclesSinceLastCoinGeneration;
	private boolean justPlanted;

	public Sunflower(GameWorld game, Position position) {
		super(game, position, INITIAL_HEALTH, Messages.SUNFLOWER_NAME, Messages.SUNFLOWER_SYMBOL,
				Messages.SUNFLOWER_NAME_AND_SHORTCUT, COST, DAMAGE);
		this.cyclesSinceLastCoinGeneration = 0;
		this.justPlanted = true;
	}

	public Sunflower() {
		this(null, null);
	}

	@Override
	public void update() {
		if (justPlanted) {
			justPlanted = false;
			return;
		}
		cyclesSinceLastCoinGeneration++;
		if (cyclesSinceLastCoinGeneration == COOLDOWN) {
			game.addSun();
			cyclesSinceLastCoinGeneration = 0;
		}
	}

	@Override
	public Plant create(GameWorld game, Position pos) {
		return new Sunflower(game, pos);
	}

}
