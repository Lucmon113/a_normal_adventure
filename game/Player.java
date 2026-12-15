public class Player {
    Inventory inventory = new Inventory();
    boolean injured = false;
    boolean bunkerLockedRooms = false;
    boolean hasGloves = false;
    boolean hasBandages = false;
    boolean hasFlare = false;
    boolean hasKeys = false;
    boolean hasCanteen = false;
    boolean canteenFilled = false;
    boolean hasLongRope = false;
    boolean dehydrated = false;
    boolean hasDragonEgg = false;

    void resetForNewLoop() {
        inventory = new Inventory();
        injured = false;
        bunkerLockedRooms = false;
        hasGloves = false;
        hasBandages = false;
        hasFlare = false;
        hasKeys = false;
        hasCanteen = false;
        canteenFilled = false;
        hasLongRope = false;
        dehydrated = false;
        hasDragonEgg = false;
    }

    boolean hasRope() {
        return inventory.has("Rope") || inventory.has("Long rope") || hasLongRope;
    }
}