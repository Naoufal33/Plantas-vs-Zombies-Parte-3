package tp1.pvz.logic.gameObjects;

import tp1.pvz.logic.GameWorld;
import tp1.pvz.logic.Position;
import tp1.pvz.view.Messages;

public class SportyZombie extends Zombie {
	
	private static final int MOVE_EVERY_CYCLES = 1;
	private static final int INITIAL_HEALTH = 2;
	
	public SportyZombie(GameWorld game, Position position) {
		super(game, position, INITIAL_HEALTH, MOVE_EVERY_CYCLES,
				Messages.SPORTY_ZOMBIE_NAME, Messages.SPORTY_ZOMBIE_SYMBOL);
	}
	public SportyZombie() {
		this(null, null); 
	}

	@Override
	public Zombie create(GameWorld game, Position pos) {
		return new SportyZombie(game, pos); 
	}
	

}
