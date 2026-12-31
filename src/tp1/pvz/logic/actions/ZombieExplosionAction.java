package tp1.pvz.logic.actions;

import tp1.pvz.logic.Position;
import tp1.pvz.logic.gameObjects.GameItem;

public class ZombieExplosionAction extends ExplosionAction {

	public ZombieExplosionAction(Position position, int damage) {
		super(position, damage);

	}

	@Override
	protected void attack(GameItem item) {
		item.receiveZombieAttack(damage);

	}

}
