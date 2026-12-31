package tp1.pvz.logic.gameObjects;

import tp1.pvz.logic.GameWorld;
import tp1.pvz.logic.Position;
import tp1.pvz.logic.actions.ZombieExplosionAction;
import tp1.pvz.view.Messages;

public class ExplosiveZombie extends Zombie {

	private static final int MOVE_EVERY_CYCLES = 2;
	private static final int INITIAL_HEALTH = 5;
	private static final int EXPLOSION_DAMAGE = 3; 

	public ExplosiveZombie(GameWorld game, Position position) {
		super(game, position,  INITIAL_HEALTH, MOVE_EVERY_CYCLES,
				Messages.EXPLOSIVE_ZOMBIE_NAME, Messages.EXPLOSIVE_ZOMBIE_SYMBOL);
	}

	public ExplosiveZombie() {
		this(null, null); 
	}

	@Override
	public Zombie create(GameWorld game, Position pos) {
		return new ExplosiveZombie(game, pos); 
	}
	
	@Override 
	public void onExit() {
		super.onExit();
		game.pushAction(new ZombieExplosionAction(position, EXPLOSION_DAMAGE));
	}

}
