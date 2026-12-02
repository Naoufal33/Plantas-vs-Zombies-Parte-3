package tp1.pvz.logic.gameObjects;

import tp1.pvz.logic.GameWorld;
import tp1.pvz.logic.Position;

public abstract class Plant extends GameObject {

	private final int cost;
	private final String description;

	protected Plant(GameWorld game, Position pos, int health, String name, String symbol, String descriptionFormat, int cost, int damage, int initialHealth) {
		super(game, pos, health, name, symbol);
		this.cost = cost;
		this.description = descriptionFormat.formatted(cost, damage, initialHealth);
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

	public abstract Plant create(Position pos, GameWorld game);

}
