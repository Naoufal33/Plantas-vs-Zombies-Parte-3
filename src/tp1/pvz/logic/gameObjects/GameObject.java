package tp1.pvz.logic.gameObjects;

import tp1.pvz.logic.GameWorld;
import tp1.pvz.logic.Position;
import tp1.pvz.view.Messages;

public abstract class GameObject implements GameItem {

	protected Position position;
	protected int health;
	protected GameWorld game;
	private final String name;
	private final String symbol;

	protected GameObject(GameWorld game, Position pos, int health, String name, String symbol) {
		this.game = game;
		this.position = pos;
		this.health = health;
		this.name = name;
		this.symbol = symbol;
	}

	
	public boolean isInPosition(Position position) {
		return this.position.equals(position);
	}

	public boolean isAlive() {
		return health > 0;
	}

	@Override
	public boolean receivePlantAttack(int damage) {
		return false;
	}

	@Override
	public boolean receiveZombieAttack(int damage) {
		return false;
	}

	protected void receiveDamage(int damage) {
		this.health = Math.max(0, this.health - damage);
	}
	protected void kill() {
		this.health = 0; 
	}

	public Position getPosition() {
		return new Position(position.row(), position.col());
	}

	public String getIcon() {
		return String.format(Messages.GAME_OBJECT_ICON, getSymbol(), this.health);
	}

	public abstract void update();

	public String getName() {
		return this.name;
	}

	public String getSymbol() {
		return this.symbol;
	}

	public void onEnter() {
	}

	public void onExit() {
	}

	public boolean catchObject() {
		return false;
	}

	public boolean isSolid() {
		return true;
	}
	@Override
	public boolean receivePlantExplosion(int damage) {
		return false; 
	}

}
