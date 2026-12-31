package tp1.pvz.logic;

import java.util.Random;

import tp1.pvz.logic.gameObjects.Sun;

public class SunsManager {

	private static final int COOLDOWN = 5;

	private GameWorld game;
	private int cooldown;
	private Random rand;
	private int generatedSuns;
	private int caughtSuns;

	public SunsManager(GameWorld game, Random rand) {
		this.game = game;
		this.rand = rand; 
		this.cooldown = 0;
		this.generatedSuns = 0;
		this.caughtSuns = 0;
	}

	public void update() {
		if (cooldown >= COOLDOWN) {
			addSun();
			cooldown = 0;
		}
		cooldown++;
	}

	public void addSun() {
		int row = rand.nextInt(GameWorld.NUM_ROWS);
		int col = rand.nextInt(GameWorld.NUM_COLS);

		game.addObject(new Sun(game, new Position(row, col)));
		generatedSuns++;
	}

	public int getGeneratedSuns() {
		return this.generatedSuns;
	}

	public int getCaughtSuns() {
		return this.caughtSuns;
	}

	public void sunCaught() {
		this.caughtSuns++;
	}
}
