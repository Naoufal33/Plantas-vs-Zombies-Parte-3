package tp1.pvz.logic;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Random;

import tp1.pvz.control.Level;
import tp1.pvz.exceptions.RecordException;
import tp1.pvz.logic.actions.GameAction;
import tp1.pvz.logic.gameObjects.GameItem;
import tp1.pvz.logic.gameObjects.GameObject;
import tp1.pvz.logic.gameObjects.Plant;
import tp1.pvz.logic.gameObjects.Zombie;
import tp1.pvz.logic.record.FileRecordsManager;
import tp1.pvz.logic.record.RecordsManager;

public final class Game implements GameStatus, GameWorld, GameModel {

	private static final int INITIAL_COINS = 50;
	private int cycles;
	private int coins;
	private long longSeed;
	private Random rand;
	private boolean playerQuit;
	private GameObjectContainer objects;
	private ZombiesManager zombiesManager;
	private Level level;
	private boolean sunCaughtThisCycle;
	private SunsManager sunsManager;
	private Deque<GameAction> actions;
	private RecordsManager recordsManager;
	private int score;

	public Game(long seed, Level level) throws RecordException {
		this.longSeed = seed;
		this.level = level;
		this.rand = new Random(seed);
		this.cycles = 0;
		this.coins = INITIAL_COINS;
		this.objects = new GameObjectContainer();
		this.zombiesManager = new ZombiesManager(this, level, rand);
		this.sunsManager = new SunsManager(this, this.rand);
		this.sunCaughtThisCycle = false;
		this.actions = new ArrayDeque<>();
		this.recordsManager = new FileRecordsManager();
		this.recordsManager.load();
		this.score = 0;

	}

	public String positionToString(Position position) {
		return this.objects.positionToString(position);
	}

	public int getCycles() {
		return cycles;
	}

	public int getCoins() {
		return this.coins;
	}

	public int getRemainingZombies() {
		return this.zombiesManager.getRemainingZombies();
	}

	@Override
	public boolean hasGameFinished() {
		return playerQuits() || playerWins() || zombiesManager.doZombiesReachedTheHouse();
	}

	public boolean playerWins() {
		return zombiesManager.allZombiesWereKilled();
	}

	public boolean playerQuits() {
		return this.playerQuit;
	}

	public void quit() {
		this.playerQuit = true;
	}

	public void update() {
		this.sunCaughtThisCycle = false;
		executePendingActions();

		this.zombiesManager.addZombie();
		this.sunsManager.update();

		this.objects.update();

		boolean deadRemoved = true;
		while (deadRemoved || arePendingActions()) {
			executePendingActions();
			deadRemoved = this.objects.removeDead();
		}

		this.cycles++;
	}

	public void reset() {
		this.rand = new Random(this.longSeed);
		this.cycles = 0;
		this.sunCaughtThisCycle = false;
		this.coins = INITIAL_COINS;
		this.playerQuit = false;
		this.objects = new GameObjectContainer();
		this.zombiesManager = new ZombiesManager(this, this.level, this.rand);
		this.sunsManager = new SunsManager(this, this.rand);
		this.actions = new ArrayDeque<>();
		this.score = 0;
	}

	private void buyWithCoins(int cost) {
		this.coins -= cost;
	}

	public boolean isEmpty(Position pos) {
		return this.objects.isEmpty(pos);
	}

	public boolean isInsideBoard(Position p) {
		return p.row() >= 0 && p.row() < Game.NUM_ROWS && p.col() >= 0 && p.col() < Game.NUM_COLS;
	}

	public int plantCost(String name) {
		for (Plant p : PlantFactory.getAvailablePlants()) {
			if (p.getName().equalsIgnoreCase(name) || p.getSymbol().equalsIgnoreCase(name)) {
				return p.getCost();
			}
		}
		return 0;
	}

	@Override
	public boolean isSunCaughtThisCycle() {
		return this.sunCaughtThisCycle;
	}

	@Override
	public GameItem getGameItemInPosition(Position position) {
		return this.objects.getGameItemInPosition(position);
	}

	@Override
	public boolean isValidPlant(String plantName) {
		for (Plant p : PlantFactory.getAvailablePlants()) {
			if (p.getName().equalsIgnoreCase(plantName) || p.getSymbol().equalsIgnoreCase(plantName)) {
				return true;
			}
		}
		return false;
	}

	@Override
	public boolean isValidPosition(Position pos) {
		return isInsideBoard(pos) && isEmpty(pos);
	}

	@Override
	public void addPlant(String plantName, Position pos) {
		Plant plant = PlantFactory.spawnPlant(plantName, this, pos);
		if (plant != null) {
			this.objects.add(plant);
			buyWithCoins(plant.getCost());
		}
	}

	@Override
	public void reset(Level level, long seed) {
		this.level = level;
		this.longSeed = seed;
		reset();
	}

	@Override
	public void zombieDied() {
		this.zombiesManager.zombieDead();

	}

	@Override
	public void zombieArrived() {
		this.zombiesManager.zombieArrived();

	}

	@Override
	public boolean isValidZombie(String zombieName) {
		for (Zombie z : ZombieFactory.getAvailableZombies()) {
			if (z.getName().equalsIgnoreCase(zombieName) || z.getSymbol().equalsIgnoreCase(zombieName))
				return true;
		}
		return false;
	}

	@Override
	public void addZombie(String zombieName, Position pos) {
		if (isValidZombie(zombieName)) {
			Zombie z = ZombieFactory.spawnZombie(zombieName, this, pos);
			if (z != null) {
				addObject(z);
			}
		}
	}

	@Override
	public void addPlantCheat(String plantName, Position pos) {
		Plant plant = PlantFactory.spawnPlant(plantName, this, pos);
		if (plant != null) {
			this.objects.add(plant);
		}
	}

	@Override
	public boolean catchSun(Position pos) {
		if (sunCaughtThisCycle) {
			return false;
		}
		return this.objects.catchObject(pos);
	}

	@Override
	public void pushAction(GameAction gameAction) {
		this.actions.addLast(gameAction);
	}

	private boolean arePendingActions() {
		return !this.actions.isEmpty();
	}

	private void executePendingActions() {
		while (!this.actions.isEmpty()) {
			GameAction action = actions.removeFirst();
			action.execute(this);
		}
	}

	@Override
	public void addSun() {
		this.sunsManager.addSun(); 
	}

	@Override
	public int getGeneratedSuns() {
		return this.sunsManager.getGeneratedSuns(); 
	}

	@Override
	public int getCaughtSuns() {
		return this.sunsManager.getCaughtSuns(); 
	}

	public void updateScore(int newScore) {
		score += newScore;
	}

	@Override
	public int getScore() {
		return score;
	}

	@Override
	public int getRecord() {
		return recordsManager.getRecord(level);
	}

	@Override
	public void updateRecord() throws RecordException {
		recordsManager.updateRecord(this.level, this.score);
	}

	@Override
	public Level getLevel() {
		return this.level;
	}

	@Override
	public void sunCaught(int coins) {
		this.coins += coins;
		this.sunsManager.sunCaught();
		this.sunCaughtThisCycle = true;
	}

	@Override
	public void zombieAdded() {
		this.zombiesManager.zombieAdded();

	}

	@Override
	public void addObject(GameObject obj) {
		this.objects.add(obj);
		
	}

	@Override
	public int getNumRows() {
		return NUM_ROWS; 
	}

	@Override
	public int getNumCols() {
		return NUM_COLS; 
	}
}
