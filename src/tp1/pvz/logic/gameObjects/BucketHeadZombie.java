package tp1.pvz.logic.gameObjects;

import tp1.pvz.logic.GameWorld;
import tp1.pvz.logic.Position;
import tp1.pvz.view.Messages;

public class BucketHeadZombie extends Zombie {
	
	private static final int MOVE_EVERY_CYCLES = 4;
	private static final int INITIAL_HEALTH = 8;
	
	public BucketHeadZombie(GameWorld game, Position position) {
		super(game, position, INITIAL_HEALTH, MOVE_EVERY_CYCLES,
				Messages.BUCKET_HEAD_ZOMBIE_NAME, Messages.BUCKET_HEAD_ZOMBIE_SYMBOL);
	}
	public BucketHeadZombie() {
		this(null, null); 
	}
	@Override
	public Zombie create(GameWorld game, Position pos) {
		return new BucketHeadZombie(game, pos); 
	}

}
