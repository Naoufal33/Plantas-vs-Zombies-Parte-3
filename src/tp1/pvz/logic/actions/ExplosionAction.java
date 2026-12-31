package tp1.pvz.logic.actions;

import tp1.pvz.logic.GameWorld;
import tp1.pvz.logic.Position;
import tp1.pvz.logic.gameObjects.GameItem;

public abstract class ExplosionAction implements GameAction {

	private Position pos;
	protected int damage;

	protected ExplosionAction(Position position, int damage) {
		this.pos = position;
		this.damage = damage;
	}

	@Override
	public void execute(GameWorld game) {
		for (int dr = -1; dr <= 1; dr++) {
			for(int dc = -1; dc <= 1; dc++) {
				Position p = new Position(this.pos.row() + dr, this.pos.col() + dc);
				if (game.isInsideBoard(p)) {
					GameItem item = game.getGameItemInPosition(p);
					if (item != null) {
						attack(item); 
					}
				}
			}
		}
	}
	protected abstract void attack(GameItem item); 

}
