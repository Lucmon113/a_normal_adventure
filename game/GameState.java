public class GameState {
    int loopCount = 0;
    boolean loopDisabled = false;
    boolean leverBroken = false;
    boolean diedSinceDisable = false;

    void onDeathLoop() {
        loopCount++;
    }
}
