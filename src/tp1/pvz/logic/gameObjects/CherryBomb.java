package tp1.pvz.logic.gameObjects;

import tp1.pvz.logic.GameWorld;
import tp1.pvz.logic.Position;
import tp1.pvz.logic.actions.GameAction;
import tp1.pvz.logic.actions.PlantExplosionAction;
import tp1.pvz.view.Messages;

public class CherryBomb extends Plant {

	private static final int CYCLES_TO_EXPLODE = 2;
	private static final String READY_SYMBOL = "C";
	private static final int COST = 50;
	private static final int DAMAGE = 10;
	private static final int INITIAL_HEALTH = 2;

	private int cyclesUntilExplosion;

	public CherryBomb(GameWorld game, Position pos) {
		super(game, pos, INITIAL_HEALTH, Messages.CHERRY_BOMB_NAME, Messages.CHERRY_BOMB_SYMBOL,
				Messages.CHERRY_BOMB_NAME_SHORTCUT, COST, DAMAGE);
		this.cyclesUntilExplosion = CYCLES_TO_EXPLODE;
	}

	public CherryBomb() {
		this(null, null); 
	}

	@Override
	public Plant create(GameWorld game, Position pos) {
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
		game.pushAction(new PlantExplosionAction(position, DAMAGE));
		game.pushAction(new GameAction() {
			@Override
			public void execute(GameWorld game) {
				kill(); 
			}
		}); 
	}

	@Override
	public String getSymbol() {
		return cyclesUntilExplosion == 0 ? READY_SYMBOL : super.getSymbol();
	}

}
