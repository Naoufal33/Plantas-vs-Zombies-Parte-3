package tp1.pvz.logic.gameObjects;


public interface GameItem {
	
	public boolean receivePlantAttack(int damage); 
	
	public boolean receiveZombieAttack(int damage); 
	
	public boolean receiveExplosion(int damage); 

}
