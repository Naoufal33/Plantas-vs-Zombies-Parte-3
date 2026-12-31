package tp1.pvz.logic.gameObjects;

import tp1.pvz.logic.GameWorld;
import tp1.pvz.logic.Position;
import tp1.pvz.view.Messages;

public class Peashooter extends Plant {

	private static final int COST = 50;
	private static final int DAMAGE = 1;
	private static final int INITIAL_HEALTH = 3;

	public Peashooter(GameWorld game, Position position) {
		super(game, position, INITIAL_HEALTH, Messages.PEASHOOTER_NAME, Messages.PEASHOOTER_SYMBOL,
				Messages.PEASHOOTER_NAME_AND_SHORTCUT, COST, DAMAGE);
	}

	public Peashooter() {
		this(null, null); 
	}

	@Override
	public void update() {
		shoot();
	}

	private void shoot() {
		int c = this.position.col() + 1;
		while (c < GameWorld.NUM_COLS) {
			Position target = new Position(this.position.row(), c);
			GameItem item = game.getGameItemInPosition(target);

			if (item != null && item.receivePlantAttack(DAMAGE))
				break;

			c++;
		}
	}

	@Override
	public Plant create(GameWorld game, Position pos) {
		return new Peashooter(game, pos);
	}
}
