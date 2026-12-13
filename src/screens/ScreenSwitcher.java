package screens;

/** The class (interface) that determines which “screen” the user is shown.
 */
public interface ScreenSwitcher {
	int MENU_SCREEN = 0;
	int LEVEL_SCREEN = 1;
	int GAME_SCREEN = 2;
	int SANDBOX_SCREEN = 3;
	int INFO_SCREEN = 4;
	
	/**
	 * Switches the current screen to the screen coded to the value of i
	 * @param i the number of the screen to switch to
	 */
	void switchScreen(int i);
}
