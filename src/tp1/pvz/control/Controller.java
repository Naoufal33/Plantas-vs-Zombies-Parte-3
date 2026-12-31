package tp1.pvz.control;

import tp1.pvz.control.commands.Command;
import tp1.pvz.exceptions.GameException;
import tp1.pvz.exceptions.RecordException;
import tp1.pvz.logic.GameModel;
import tp1.pvz.view.GameView;

/**
 * Input/output coordinator of the game (the C in MVC).
 */
public class Controller {
	private final GameModel game;
	private final GameView view;

	public Controller(GameModel game, GameView view) {
		this.game = game;
		this.view = view;
	}

	/**
	 * Runs the game loop delegating actions to Commands.
	 */
	public void run() {
		view.showGame();
		while (!game.hasGameFinished()) {
			String[] words = view.getPrompt();
			try {
				Command command = Command.parse(words);

				command.execute(game, view);

			} catch (GameException e) {
				view.showError(e.getMessage());
			}
		}
		try {
			game.updateRecord();
		} catch (RecordException e) {
			view.showError(e.getMessage());
		}

		view.showEndMessage();
	}
}