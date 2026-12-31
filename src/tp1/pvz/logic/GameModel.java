package tp1.pvz.logic;

import tp1.pvz.control.Level;
import tp1.pvz.exceptions.RecordException;

public interface GameModel {
	void reset();

	void reset(Level level, long seed);

	void update();

	void quit();

	boolean isValidPlant(String plantName);

	boolean isValidPosition(Position pos);

	int plantCost(String plantName);

	int getCoins();

	void addPlant(String plantName, Position pos);
	
	boolean isValidZombie(String zombieName); 
	
	void addZombie(String zombieName, Position pos); 
	
	void addPlantCheat(String plantName, Position pos);
	
	boolean catchSun(Position pos); 
	
	int getRecord();
	Level getLevel(); 
	
	boolean isSunCaughtThisCycle();
	
	boolean hasGameFinished();
	void updateRecord() throws RecordException; 
}
