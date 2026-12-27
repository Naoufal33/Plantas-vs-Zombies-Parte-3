package tp1.pvz.logic.gameObjects;

import tp1.pvz.logic.GameWorld;
import tp1.pvz.logic.Position;
import tp1.pvz.view.Messages;

public class Sun extends GameObject {
	
	private static final int INITIAL_HEALTH = 11;
	private static final int SUNCOINS_VALUE = 10; 

	public Sun(GameWorld game, Position pos) {
		super(game, pos, INITIAL_HEALTH, Messages.SUN_NAME, Messages.SUN_SYMBOL);
	}
	
	public Sun() {
		super(null, null, 0, Messages.SUN_NAME, Messages.SUN_SYMBOL);
	}

	@Override
	public void update() {
		receiveDamage(1);  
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
