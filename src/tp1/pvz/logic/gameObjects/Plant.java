package tp1.pvz.logic.gameObjects;

import tp1.pvz.logic.GameWorld;
import tp1.pvz.logic.Position;
import tp1.pvz.view.Messages;

public abstract class Plant extends GameObject {

	private final int cost;
	private final String description;

	protected Plant(GameWorld game, Position pos, int health, 
			String name, String symbol, String nameAndShortcut, int cost, int damage) {
		super(game, pos, health, name, symbol);
		this.cost = cost;
		this.description = Messages.PLANT_DESCRIPTION.formatted(nameAndShortcut, cost, damage, health);
	}

	public String getDescription() {
		return description;
	}

	@Override
	public boolean receiveZombieAttack(int damage) {
		if (isAlive()) {
			receiveDamage(damage);
			return true;
		}
		return false;
	}

	public int getCost() {
		return cost;
	}

	public abstract Plant create(GameWorld game, Position pos);

}
