package tp1.pvz.logic.gameObjects;

import tp1.pvz.logic.GameWorld;
import tp1.pvz.logic.Position;
import tp1.pvz.view.Messages;

public abstract class Zombie extends GameObject {

	private static final int DAMAGE = 1;
	private static final int NORMAL_DEATH_SCORE = 10;
	private static final int EXPLOSION_DEATH_SCORE = 20;
	private int cyclesSinceLastMovement;
	private int speed;
	private boolean diedByExplosion;
	private final int initialHealth;

	protected Zombie(GameWorld game, Position position, int health, int speed, String name, String symbol) {
		super(game, position, health, name, symbol);
		this.initialHealth = health; 
		this.speed = speed;
		cyclesSinceLastMovement = 0;
		diedByExplosion = false;

	}

	@Override
	public void update() {
		if (!isAlive()) {
			return;
		}
		GameItem item = game.getGameItemInPosition(this.position.left());
		if (item != null && item.receiveZombieAttack(DAMAGE)) {
			cyclesSinceLastMovement = 0;
		} else if (canMove()) {
			if (cyclesSinceLastMovement >= speed) {
				this.position = this.position.left();
				cyclesSinceLastMovement = 1;
				if (this.position.col() < 0) {
					game.zombieArrived();
				}
				item = game.getGameItemInPosition(this.position.left());
				if (item != null && item.receiveZombieAttack(DAMAGE)) {
					cyclesSinceLastMovement = 0;
				}
			} else {
				cyclesSinceLastMovement++;
			}
		} else {
			if (cyclesSinceLastMovement < speed) {
				cyclesSinceLastMovement++;
			}
		}
	}

	private boolean canMove() {
		return game.isEmpty(this.position.left());
	}

	@Override
	public boolean receivePlantAttack(int damage) {
		if (isAlive()) {
			receiveDamage(damage);
			return true;
		}
		return false;
	}

	public String getDescription() {
		return String.format(Messages.ZOMBIE_DESCRIPTION, getName(), speed, DAMAGE, initialHealth);
	}

	@Override
	public void onEnter() {
		game.zombieAdded();
	}

	@Override
	public void onExit() {
		if (diedByExplosion)
			game.updateScore(EXPLOSION_DEATH_SCORE);
		else
			game.updateScore(NORMAL_DEATH_SCORE);
		game.zombieDied();
	}

	public abstract Zombie create(GameWorld game, Position pos);

	@Override
	public boolean receivePlantExplosion(int damage) {
		if (this.isAlive()) {
			receiveDamage(damage);
			if (!this.isAlive())
				this.diedByExplosion = true;
			return true;
		}

		return false;
	}

}
