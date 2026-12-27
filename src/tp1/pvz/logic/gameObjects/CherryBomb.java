package tp1.pvz.logic.gameObjects;

import tp1.pvz.logic.GameWorld;
import tp1.pvz.logic.Position;
import tp1.pvz.logic.actions.ExplosionAction;
import tp1.pvz.view.Messages;

public class CherryBomb extends Plant {

	private static final int COST = 50;
	private static final int DAMAGE = 10;
	private static final int INITIAL_HEALTH = 2;

	private int cyclesUntilExplosion;

	public CherryBomb(GameWorld game, Position pos) {
		super(game, pos, INITIAL_HEALTH, Messages.CHERRY_BOMB_NAME, Messages.CHERRY_BOMB_SYMBOL,
				Messages.CHERRY_BOMB_DESCRIPTION, COST, DAMAGE, INITIAL_HEALTH);
		this.cyclesUntilExplosion = 2;
	}

	public CherryBomb(Position pos, GameWorld game) {
		this(game, pos);
	}

	public CherryBomb() {
		super(null, null, 0, Messages.CHERRY_BOMB_NAME, Messages.CHERRY_BOMB_SYMBOL,
				Messages.CHERRY_BOMB_DESCRIPTION, COST, DAMAGE, INITIAL_HEALTH);
	}

	@Override
	public Plant create(Position pos, GameWorld game) {
		return new CherryBomb(game, pos);
	}

	@Override
	public void update() {
		if (isAlive()) {
			if (cyclesUntilExplosion == 0) {
				explode();
			} else {
				cyclesUntilExplosion--;
			}
		}
	}

	private void explode() {
		this.kill(); 
		game.pushAction(new ExplosionAction(position, DAMAGE, true));
	}

	@Override
	public String getSymbol() {
		return cyclesUntilExplosion == 0 ? "C" : super.getSymbol();
	}

}
