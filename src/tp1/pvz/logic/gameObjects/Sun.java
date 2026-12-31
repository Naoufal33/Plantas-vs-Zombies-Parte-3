package tp1.pvz.logic.gameObjects;

import tp1.pvz.logic.GameWorld;
import tp1.pvz.logic.Position;
import tp1.pvz.view.Messages;

public class Sun extends GameObject {
	
	private static final int INITIAL_HEALTH = 11;
	private static final int SUNCOINS_VALUE = 10; 
	private static final int DECAY_PER_CYCLE = 1;

	public Sun(GameWorld game, Position pos) {
		super(game, pos, INITIAL_HEALTH, Messages.SUN_NAME, Messages.SUN_SYMBOL);
	}
	
	

	@Override
	public void update() {
		receiveDamage(DECAY_PER_CYCLE);  
	}

	@Override
	public boolean isSolid() {
		return false;
	}

	@Override 
	public boolean catchObject() {
		this.kill();
		game.sunCaught(SUNCOINS_VALUE); 
		return true;
		
	}
	
	
}
