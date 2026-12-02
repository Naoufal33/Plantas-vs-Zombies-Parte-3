package tp1.pvz.logic.gameObjects;

import tp1.pvz.logic.GameWorld;
import tp1.pvz.logic.Position;
import tp1.pvz.view.Messages;

public class Peashooter extends Plant {

	public static final int COST = 50;
	private static final int DAMAGE = 1;
	private static final int INITIAL_HEALTH = 3;

	public Peashooter(Position position, GameWorld game) {
		super(game, position, INITIAL_HEALTH, Messages.PEASHOOTER_NAME, Messages.PEASHOOTER_SYMBOL,
				Messages.PEASHOOTER_DESCRIPTION, COST, DAMAGE, INITIAL_HEALTH);
	}

	public Peashooter() {
		super(null, null, 0, Messages.PEASHOOTER_NAME, Messages.PEASHOOTER_SYMBOL,
				Messages.PEASHOOTER_DESCRIPTION, COST, DAMAGE, INITIAL_HEALTH);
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

	public static String shortName() {
		return Messages.PEASHOOTER_NAME;
	}


	@Override
	public Plant create(Position pos, GameWorld game) {
		return new Peashooter(pos, game);
	}
}
