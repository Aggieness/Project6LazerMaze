package screens;

/** The class (interface) that determines which “screen” the user is shown. 
 * @author Zach Shen
 * @version 5/25/2026
 */
public interface ScreenSwitcher {
	public static final int MENU_SCREEN = 0;
	public static final int GAME_SCREEN = 1;
	public static final int EXPLORE_SCREEN = 2;
	public static final int INSTRUCTIONS_SCREEN = 3;
	public static final int MESSAGE_SCREEN = 4;
	public static final int GAME_OVER_SCREEN = 5;
	public static final int WIN_SCREEN = 6;
	
	/**
	 * Switches the current screen to the screen coded to the value of i
	 * @param i the number of the screen to switch to
	 */
	public void switchScreen(int i);
}
