package tp1.pvz.logic.gameObjects;

import tp1.pvz.logic.GameWorld;
import tp1.pvz.logic.Position;
import tp1.pvz.view.Messages;

public class WallNut extends Plant {
	
	private static final int COST = 50;
	private static final int DAMAGE = 0;
	private static final int INITIAL_HEALTH = 10;

	public WallNut(GameWorld game, Position pos) {
		super(game, pos, INITIAL_HEALTH, Messages.WALL_NUT_NAME, Messages.WALL_NUT_SYMBOL,
				Messages.WALL_NUT_NAME_SHORTCUT, COST, DAMAGE);
	}

	public WallNut() {
		this(null, null);
	}

	@Override
	public Plant create(GameWorld game, Position pos) {
		return new WallNut(game, pos); 
	}

	@Override
	public void update() {
	}

}
