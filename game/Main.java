public class Main {
    private final Player player = new Player();
    private final GameState state = new GameState();

    public static void main(String[] args) {
        System.out.println("A normal adventure");
        new Main().run();
    }

    void run() {
        startLoop();
    }

    void startLoop() {
        player.resetForNewLoop();
        System.out.println("\nWhile walking through the forest, you find a cave, do you go in? [Y][N]");
        String input = UserInput.raw().trim().toLowerCase();
        if (input.equals("norixius")) {
            dragonEgg();
            return;
        }
        if (input.equals("y")) {
            enterCave();
        } else if (input.equals("n")) {
            returnToTown();
        } else {
            System.out.println("Invalid input. Please enter Y or N.");
            startLoop();
        }
    }

    void enterCave() {
        if (state.loopCount >= 8) {
            System.out.println("\nYou are scared. You have been here before, multiple times.");
            System.out.println("You need to find a way out.");
        } else if (state.loopCount >= 5) {
            System.out.println("\nYou have been here before. You remember.");
        } else if (state.loopCount >= 3) {
            System.out.println("\nYou recognize this area.");
        } else {
            System.out.println("\nYou step into the cave. The air is cold and smells of wet dirt.");
            System.out.println("You take one more step forward --");
            System.out.println("-- and the floor gives out beneath you.");
            System.out.println("\nYou tumble into darkness and land hard on your left leg.");
            System.out.println("Pain shoots up your leg. You've twisted it badly --");
            System.out.println("you don't think you will be able to carry much.");
        }

        player.injured = true;

        if (state.loopDisabled && state.diedSinceDisable) {
            System.out.println("\nYou feel as if you are in danger.");
        }
        System.out.println("\nAs your eyes adjust to the darkness, you spot a FLASHLIGHT lying near the rubble.");
        System.out.println("Deeper in, the passage continues into total darkness.");
        System.out.println("Pick up the flashlight [E] or leave it behind [Q]?");
        if (UserInput.choice("E", "Q").equals("E")) {
            if (player.inventory.add("Flashlight")) {
                System.out.println("It clicks on -- weak, but working.");
            }
        } else {
            System.out.println("\nYou leave the flashlight behind and walk slowly into the dark.");
        }
        approachSign();
    }

    void approachSign() {
        System.out.println("\nA short way ahead, the passage splits. An old wooden sign stands at the fork.");
        if (player.inventory.has("Flashlight")) {
            System.out.println("In the flashlight beam you can read it clearly:");
            System.out.println("  \"BUNKER TO THE RIGHT -- AUTHORIZED PERSONNEL ONLY\"");
            System.out.println("  \"UNSTABLE CAVE AREA TO THE LEFT -- DANGEROUS\"");
        } else {
            System.out.println("It's too dark to read the whole sign. Fragments of faded paint:");
            System.out.println("  \"BUNKER ---- RIGHT\"");
            System.out.println("  \"CAVE ------ AREA --- LEFT\"");
        }
        System.out.println("\nWhich way? [1] = left (cave)   [2] = right (bunker)");
        if (UserInput.choice("1", "2").equals("1")) {
            stage2bCaveSystem();
        } else {
            stage2aBunker();
        }
    }

    void stage2bCaveSystem() {
        System.out.println("\nThe left passage narrows. The walls are slick with moisture.");
        System.out.println("The air is damp and cold. Somewhere ahead, you hear the sound of water.");
        System.out.println("Your leg throbs with every step.");
        System.out.println("\nA pool of still water lies ahead, fed by a thin trickle from the rocks.");
        System.out.println("You're thirsty. The water looks clean enough.");
        if (player.inventory.has("Flashlight")) {
            System.out.println("Your flashlight beam sweeps across the pool --");
            System.out.println("and catches something. Two pale points of light, just beneath the surface.");
            System.out.println("Eyes. Something is in the water, watching you.");
        } else {
            System.out.println("In the dark, the water is just a sound and a faint glimmer.");
            System.out.println("You can't see anything else.");
        }

        System.out.println("\n[1] Drink from the water   [2] Keep moving forward");
        if (UserInput.choice("1", "2").equals("1")) {
            drinkWater();
        } else {
            enterRavine();
        }
    }

    void drinkWater() {
        System.out.println("\nYou kneel at the edge of the pool and cup the water to your mouth.");
        System.out.println("It's cold and clean -- and then something cold wraps around your wrist.");
        System.out.println("You barely have time to scream before the water pulls you under.");
        death("The pool is still again. The trickle continues.");
    }

    void enterRavine() {
        System.out.println("\nYou leave the pool behind and press on.");
        System.out.println("The passage opens into a wide ravine. The walls glitter faintly --");
        System.out.println("glowing gems embedded in the rock, casting a pale blue light.");
        System.out.println("Ahead, a bridge spans the gap. It looks... wrong.");

        if (player.inventory.has("Flashlight")) {
            System.out.println("\nYour beam picks out the details:");
            System.out.println("The gems sit in cracked stone -- the ceiling above them is fractured.");
            System.out.println("The bridge's anchor posts are half-rotted through.");
            System.out.println("Neither route looks safe.");
        }

        System.out.println("\n[1] Go for the gems   [2] Cross the bridge   [Q] Turn back");
        switch (UserInput.choice("1", "2", "Q")) {
            case "1" -> gemCollapse();
            case "2" -> bridgeCollapse();
            default -> retreatFromRavine();
        }
    }

    void gemCollapse() {
        System.out.println("\nYou approach the wall and reach for the nearest gem.");
        System.out.println("It's wedged deep. You grip it and pull --");
        System.out.println("-- the stone around it shifts. A hairline crack races upward.");
        System.out.println("You look up just in time to see the ceiling come down.");
        death("The ravine is quiet again. The gems glow on, undisturbed.");
    }

    void bridgeCollapse() {
        System.out.println("\nYou step onto the bridge. The planks groan under your weight.");
        System.out.println("You're halfway across when a rope snaps like a gunshot.");
        System.out.println("The bridge lurches. You grab for the railing --");
        System.out.println("-- and the whole span gives way beneath you.");
        death("Far below, the ravine swallows the sound of the fall.");
    }

    void retreatFromRavine() {
        System.out.println("\nYou step back from the ravine's edge. Whatever's down there can wait.");
        System.out.println("You limp back the way you came, past the pool, back to the fork.");
        approachSign();
    }

    void stage2aBunker() {
        System.out.println("\nYou take the right passage. The rock gives way to poured concrete,");
        System.out.println("then to a floor of dull steel grating. Pipes run along the ceiling,");
        System.out.println("furred with dust. This is not a cave anymore. This is a building, buried alive.");
        System.out.println("It has been alone a long time. The concrete is stained in water-rings.");

        System.out.println("\nThe passage ends at a blast door -- a slab of steel the colour of dried blood.");
        System.out.println("Beside it, two levers rise from the wall, one left, one right.");
        System.out.println("Above them, a sign is bolted to the concrete.");

        if (player.inventory.has("Flashlight")) {
            System.out.println("\nYour beam finds the sign. The letters are chiseled deep:");
            System.out.println("  \"BLAST DOOR SEQUENCE: RIGHT LEVER FIRST, THEN LEFT.\"");
            System.out.println("  \"REVERSE ORDER WILL ENGAGE AUXILIARY LOCKS.\"");
        } else {
            System.out.println("\nIt's too dark to read. The sign is a slab of cold metal and");
            System.out.println("the faintest ridges under your fingertips. Nothing more.");
        }

        System.out.println("\nWhich lever do you pull first?");
        System.out.println("[1] Left lever   [2] Right lever");

        if (UserInput.choice("1", "2").equals("2")) {
            System.out.println("\nYou pull the RIGHT lever. It resists, then slams down with a heavy CLUNK.");
            System.out.println("Now the left one. [1]");
            UserInput.choice("1");
            System.out.println("\nThe LEFT lever drops. Gears grind somewhere in the wall.");
            System.out.println("The blast door shudders and begins to rise.");
        } else {
            System.out.println("\nYou pull the LEFT lever. It resists, then slams down with a heavy CLUNK.");
            System.out.println("Now the right one. [2]");
            UserInput.choice("2");
            System.out.println("\nThe RIGHT lever drops. Gears grind somewhere in the wall --");
            System.out.println("but the sound is different. Heavier. Somewhere deeper in the bunker,");
            System.out.println("bolts slide home, one after another, patient as a closing throat.");
            System.out.println("The blast door begins to rise anyway.");
            player.bunkerLockedRooms = true;
        }

        System.out.println("\nThe door is open. Beyond it, darkness and stale air.");
        enterBunkerInterior();
    }

    void enterBunkerInterior() {
        System.out.println("\nYou step through the blast door. A corridor of grey concrete and");
        System.out.println("dead strip-lights stretches away. The bunker hasn't breathed in decades.");
        securityPost();
    }

    void securityPost() {
        System.out.println("\nThe first door on the left stands open. A security post --");
        System.out.println("a desk, a dead monitor, a rack of empty clipboards.");
        System.out.println("The corridor continues past it into darkness.");
        System.out.println("\n[1] Enter the security post   [2] Pass it by");
        if (UserInput.choice("1", "2").equals("1")) {
            System.out.println("\nYou step inside. Dust sheets everything.");
            if (player.inventory.has("Flashlight")) {
                System.out.println("Your beam catches a drawer hanging open beneath the desk.");
                System.out.println("Inside: a small set of KEYS and an empty CANTEEN.");
                System.out.println("Take the keys [E], take the canteen [F], or leave both [Q]?");

                String choice = UserInput.choice("E", "F", "Q");
                switch (choice) {
                    case "E" -> {
                        if (player.inventory.add("Keys")) player.hasKeys = true;
                        System.out.println("There's also an empty canteen. Take it too? [F] yes / [Q] no");
                        if (UserInput.choice("F", "Q").equals("F")) {
                            if (player.inventory.add("Canteen (empty)")) player.hasCanteen = true;
                        }
                    }
                    case "F" -> {
                        if (player.inventory.add("Canteen (empty)")) player.hasCanteen = true;
                        System.out.println("There's also a set of keys. Take them too? [E] yes / [Q] no");
                        if (UserInput.choice("E", "Q").equals("E")) {
                            if (player.inventory.add("Keys")) player.hasKeys = true;
                        }
                    }
                    default -> System.out.println("\nYou leave the drawer as it is and step back out.");
                }
            } else {
                System.out.println("It's too dark to search properly. You run your hands over the desk");
                System.out.println("and find nothing but dust and cold metal --");
                System.out.println("except for a shape your fingers recognize. A canteen.");
                System.out.println("\n[E] Take the canteen   [Q] Leave it");
                if (UserInput.choice("E", "Q").equals("E")) {
                    if (player.inventory.add("Canteen (empty)")) player.hasCanteen = true;
                }
            }
        } else {
            System.out.println("\nYou pass the security post without stopping.");
        }
        medicalRoom();
    }

    void medicalRoom() {
        System.out.println("\nFurther down the corridor, a door marked with a faded red cross.");
        System.out.println("MEDICAL. The handle doesn't move.");
        if (player.bunkerLockedRooms) {
            System.out.println("The door is locked -- a heavy bolt has engaged from the inside.");
            System.out.println("You hear nothing beyond it. You move on.");
            lockerRoom();
            return;
        }

        System.out.println("The door gives with a groan. Inside: an overturned cot, a smashed cabinet.");
        System.out.println("On the floor, half under the cot, you spot a roll of BANDAGES.");
        System.out.println("\n[E] Take the bandages   [Q] Leave them");
        if (!UserInput.choice("E", "Q").equals("E")) {
            System.out.println("\nYou leave the bandages where they lie.");
            lockerRoom();
            return;
        }
        if (!player.inventory.add("Bandages")) {
            lockerRoom();
            return;
        }
        player.hasBandages = true;
        System.out.println("\nThe bandages are clean. You could use them to bind your leg --");
        System.out.println("or keep them for whatever comes next.");
        System.out.println("[1] Use them now (+1 carry capacity)   [2] Keep them for later");
        if (UserInput.choice("1", "2").equals("1")) {
            player.inventory.remove("Bandages");
            player.hasBandages = false;
            player.inventory.increaseCapacity(1);
            player.injured = false;
            System.out.println("\nYou bind your leg tightly. The pain dulls. You can move better now.");
        } else {
            System.out.println("\nYou tuck the bandages away for later.");
        }
        lockerRoom();
    }

    void lockerRoom() {
        System.out.println("\nThe next room is a locker room. Rows of dented metal lockers,");
        System.out.println("most hanging open and empty. One at the end is still closed.");
        if (player.hasKeys) {
            System.out.println("The closed locker has a small padlock. Your keys might fit.");
            System.out.println("[1] Try the keys   [2] Leave the locker alone");
            if (UserInput.choice("1", "2").equals("1")) {
                System.out.println("\nThe lock clicks open. Inside: a pair of heavy work GLOVES.");
                System.out.println("You pull them on. They fit well.");
                player.hasGloves = true;
            }
        } else {
            System.out.println("The closed locker has a small padlock, and you have no key.");
        }
        System.out.println("\nOn a bench nearby sits a heavy WATER BOTTLE, still sealed.");
        if (player.hasCanteen) {
            System.out.println("Your canteen is empty. You could fill it from the bottle.");
            System.out.println("[1] Fill the canteen   [2] Leave the bottle");
            if (UserInput.choice("1", "2").equals("1")) {
                player.canteenFilled = true;
                player.inventory.remove("Canteen (empty)");
                player.inventory.add("Canteen (full)");
                System.out.println("\nYou fill the canteen and leave the heavy bottle behind.");
            }
        } else {
            System.out.println("It's heavy -- it would take a slot in your backpack.");
            System.out.println("[E] Take the water bottle   [Q] Leave it");
            if (UserInput.choice("E", "Q").equals("E")) {
                player.inventory.add("Water bottle");
            }
        }
        if (player.hasKeys) {
            System.out.println("\nYour keys are still with you. Keep them or leave them here?");
            System.out.println("[1] Keep the keys   [2] Leave the keys in the locker room");
            if (UserInput.choice("1", "2").equals("2")) {
                player.hasKeys = false;
                player.inventory.remove("Keys");
                System.out.println("\nYou set the keys down on the bench. Someone else's problem now.");
            }
        }
        armory();
    }

    void armory() {
        System.out.println("\nAt the end of the corridor, a reinforced door marked ARMORY.");
        System.out.println("It's already ajar. Inside, racks of empty weapon mounts line the walls.");
        System.out.println("On a shelf near the door: a single emergency FLARE.");
        System.out.println("\n[E] Take the flare   [Q] Leave it");
        if (UserInput.choice("E", "Q").equals("E")) {
            if (player.inventory.add("Flare")) player.hasFlare = true;
        }
        System.out.println("\nOn a lower shelf, half-hidden under dust: an old GRENADE.");
        System.out.println("[E] Pick it up   [Q] Leave it alone");
        if (UserInput.choice("E", "Q").equals("E")) {
            System.out.println("\nYou reach for the grenade. Your fingers close around it --");
            System.out.println("-- and the pin, already loose, falls free.");
            System.out.println("The grenade detonates in your hand.");
            death("The armory is silent again. The racks rattle, then settle.");
        }

        if (!player.bunkerLockedRooms) {
            System.out.println("\nBehind a rack, you notice a second door -- unmarked, slightly recessed.");
            System.out.println("It opens easily. A small storage room. In the corner, a locked CHEST.");
            if (player.hasKeys) {
                System.out.println("\nYour keys might open it. Try? [1] yes / [2] no");
                if (UserInput.choice("1", "2").equals("1")) {
                    System.out.println("\nThe lock turns -- and the key snaps off in your hand.");
                    player.hasKeys = false;
                    player.inventory.remove("Keys");
                    System.out.println("(Keys broken.)");
                    System.out.println("Inside the chest: a coil of ROPE.");
                    player.inventory.add("Rope");
                }
            } else {
                System.out.println("The chest is locked, and you have no key. You leave it.");
            }
        } else {
            System.out.println("\nYou notice a seam in the far wall where a second door might be --");
            System.out.println("but it's sealed flush. The locking mechanism engaged. It won't open.");
        }
        commonArea();
    }

    void commonArea() {
        System.out.println("\nThe corridor opens into a wide room that must once have been a mess hall.");
        System.out.println("Overturned tables, a serving window gone dark, the ghost of old cooking in the air.");
        System.out.println("On one table, an open can of BEANS, still half-full.");
        System.out.println("[E] Eat the beans   [Q] Leave them");
        if (UserInput.choice("E", "Q").equals("E")) {
            System.out.println("\nYou eat the beans. They taste... fine. Better than fine.");
            System.out.println("Then your eyelids grow heavy. You try to stand -- and the room tilts.");
            System.out.println("You don't feel yourself hit the floor.");
            death("You never woke up. The beans were not what they seemed.");
        }
        System.out.println("\nA coil of ROPE hangs on a hook by the far door.");
        if (player.inventory.has("Rope")) {
            System.out.println("\nYou already carry rope. You knot them together --");
            System.out.println("twice the length, twice the reach.");
            player.hasLongRope = true;
            player.inventory.remove("Rope");
            player.inventory.add("Long rope");
        } else {
            System.out.println("\n[E] Take the rope   [Q] Leave it");
            if (UserInput.choice("E", "Q").equals("E")) {
                player.inventory.add("Rope");
            }
        }
        workshop();
    }

    void workshop() {
        System.out.println("\nBeyond the mess, a workshop: benches, tools rusted into their slots,");
        System.out.println("a pegboard with empty hooks. On one bench, a spare FLASHLIGHT sits in a cradle --");
        System.out.println("and beside it, a BATTERY, still sealed in its wrapper.");
        if (!player.inventory.has("Flashlight")) {
            System.out.println("\n[E] Take the flashlight   [Q] Leave it");
            if (UserInput.choice("E", "Q").equals("E")) {
                player.inventory.add("Flashlight");
            }
        }
        System.out.println("\n[E] Take the battery   [Q] Leave it");
        if (UserInput.choice("E", "Q").equals("E")) {
            player.inventory.add("Battery");
        }
        System.out.println("\nThe far door opens onto a landing. A freight elevator waits with its doors");
        System.out.println("half-open. Beside it, a stairwell climbs into cold air.");
        System.out.println("\n[1] Take the elevator   [2] Take the stairs");
        if (UserInput.choice("1", "2").equals("1")) {
            elevatorCrash();
        } else {
            stairsToStage4();
        }
    }

    void elevatorCrash() {
        System.out.println("\nYou step into the elevator. The panel flickers when you touch it.");
        System.out.println("The car is dim and smells of old grease. It groans upward for three floors,");
        System.out.println("then shudders -- then drops.");
        death("Who would try to enter an old elevator without maintenance?");
    }

    void stairsToStage4() {
        System.out.println("\nYou take the stairs instead. They climb into darkness, and somewhere above,");
        System.out.println("cold air moves. The stairwell splits at a landing --");
        System.out.println("[1] Take the stairs down (4a)   [2] Take the stairs up (4b)");
        if (UserInput.choice("1", "2").equals("1")) {
            stage4a();
        } else {
            stage4b();
        }
    }

    void stage4a() {
        System.out.println("\nYou take the stairs down. The air grows colder with every step.");
        System.out.println("Near the bottom, a step gives way under your weight.");
        System.out.println("You pitch forward and hit the landing hard --");
        if (player.inventory.has("Water bottle")) {
            System.out.println("-- and hear a crack. The water bottle on your hip has split.");
            System.out.println("Water spreads across the concrete, gone before you can save it.");
            player.inventory.remove("Water bottle");
        }
        if (player.injured) {
            System.out.println("Your twisted leg takes the impact badly. The pain sharpens.");
        }
        System.out.println("You push yourself up. Nothing broken -- but something feels different.");
        System.out.println("\nYou're in a large room, darker than anywhere you've been.");
        System.out.println("From somewhere at the back, you hear it: water. Slow, steady water.");
        System.out.println("You cross the room toward the sound.");
        System.out.println("\nAt the far end, the wall has collapsed -- a broken gap leading into");
        System.out.println("a natural cave beyond. Cold, wet air breathes through the gap.");
        System.out.println("You step through.");

        boolean tooInjured = false;

        if (player.inventory.has("Flashlight")) {
            if (player.inventory.has("Battery")) {
                System.out.println("\nYour flashlight is dimming. You swap in the fresh BATTERY.");
                System.out.println("The beam steadies -- bright and clear.");
                player.inventory.remove("Battery");
            } else {
                System.out.println("\nYour flashlight flickers weakly. No spare battery. It'll have to do.");
            }
        } else if (player.inventory.has("Flare")) {
            System.out.println("\nYou have no flashlight, but you have a FLARE.");
            System.out.println("[1] Use the flare to light your way   [2] Save it, walk blind");
            if (UserInput.choice("1", "2").equals("1")) {
                System.out.println("\nThe flare burns bright. You can see. But you only have one.");
                player.inventory.remove("Flare");
                player.hasFlare = false;
            } else {
                System.out.println("\nYou pocket the flare and walk into the dark, hands out before you.");
                tooInjured = blindWalk(player.injured);
            }
        } else {
            System.out.println("\nNo flashlight. No flare. You walk into the dark with your hands out.");
            tooInjured = blindWalk(player.injured);
        }
        System.out.println("\nThe cave narrows, then opens. Ahead, at the end of the cave, real light.");
        System.out.println("You hurry forward -- and your foot catches on something unseen.");
        System.out.println("You go down hard into thick, cold mud. It's in your eyes, your mouth.");
        System.out.println("You can't see. You can't see anything.");
        if (player.canteenFilled) {
            System.out.println("\nYou remember the canteen at your hip. You pour water over your face,");
            System.out.println("blinking, wiping. The mud clears. The way out is right there.");
            player.canteenFilled = false;
            player.inventory.remove("Canteen (full)");
        } else {
            System.out.println("\nYou have nothing to wash your eyes with. You stumble blind,");
            System.out.println("hands scraping rock, turning the wrong way in the dark --");
            death("You walked deeper into the cave, and the cave kept you. They never found you.");
        }
        System.out.println("\nYou climb out of the mud and stumble into daylight.");
        System.out.println("You're on a cliff. Below, a long drop to a green valley.");
        if (tooInjured) {
            System.out.println("\nYou reach for the rope -- and your body simply won't answer.");
            System.out.println("You slide down against the rock and look out at the valley.");
            System.out.println("The sun is going down. It's beautiful, in a way.");
            death("You sat against the rock and watched the sundown. Peaceful. Quiet.");
        }
        if (state.loopDisabled) {
            System.out.println("\nYou could sit here. Watch the sundown. Close your eyes.");
            System.out.println("[Y] Sit and watch the sundown   [1] Continue");
            if (UserInput.choice("Y", "1").equals("Y")) {
                System.out.println("\nYou sit against the rock. The sun sinks slow and red.");
                System.out.println("The valley goes gold, then grey, then dark.");
                if (player.hasDragonEgg){
                    System.out.println("\nThe egg in your backpack grows warmer. Hotter.");
                    System.out.println("You pull it out. The shell is cracking -- a web of fine gold lines.");
                    System.out.println("The egg cracks and part of the shell falls out. a small nose pokes out.");
                    System.out.println("Taking its first breaths, the small nose is covered in golden scales.");
                    System.out.println("Then it starts pushing out more of it's body, the shell cracks more.");
                    System.out.println("A small head pushes itself free. It's a small dragon, and its looking at you.");
                    System.out.println("It blinks. Then pushes itself out of the egg, Their wings spread open");
                    System.out.println("The dragon it's the size of your own torso, maybe bigger.");
                    System.out.println("It looks at you, the dragon knows you.");
                    System.out.println("You decided to name him Solarexus.");
                    System.out.println("The dragon settles against you and closes his eyes.");
                    System.out.println("The dragon is warm.");
                    System.out.println("You now have a companion, maybe your journey won't be so lonely.");
                }
                System.out.println("You close your eyes.");
                System.out.println("\n--- THE END ---");
                System.out.println("(Thanks for playing this small project, and thanks to my friends");
                System.out.println("for helping me test it and giving me advice.)");
                System.exit(0);
            }
        }
        if (!player.hasRope()) {
            System.out.println("\nYou have no rope. But the valley is right there, and you can't stay.");
            System.out.println("You start to climb. The rock is loose. Your foot slips --");
            death("You fell. You didn't get back up.");
        }
        System.out.println("\nYou anchor your rope and climb down. The descent is long and hard,");
        System.out.println("but the rope holds. Your feet touch grass. You made it.");
        System.out.println("\nYou start walking. Hours pass. Then -- a sound. Rotors.");
        System.out.println("A helicopter sweeps low over the treeline, searching.");
        if (player.hasFlare) {
            System.out.println("\nYou have one flare left. You strike it and wave it overhead.");
            System.out.println("The helicopter banks. It sees you. It comes down.");
            System.out.println("\nThe rescuers have been trying to find you for days.");
            endingThanks("You were pulled aboard. Rescued. Alive.");
        }
        System.out.println("\nYou have no flare. The helicopter passes overhead and doesn't see you.");
        System.out.println("You'll have to walk. You head in the direction it came from.");
        if (player.hasBandages) {
            System.out.println("\nThe walk is brutal. Your leg gives out on a slope, and you fall badly --");
            System.out.println("but you have the bandages. You bind the wound and keep moving.");
            System.out.println("Hours later, a search party finds you on the edge of a road.");
            System.out.println("\nThe rescuers have been trying to find you for days.");
            endingThanks("Injured, exhausted, but alive. They got you home.");
        } else {
            System.out.println("\nThe walk is brutal. Your leg gives out on a slope, and you fall badly.");
            System.out.println("You have nothing to bind the wound. You keep moving, slower and slower.");
            System.out.println("You don't make it to the road.");
            death("They found you too late. Something smelled your injury faster first.");
        }
    }

    boolean blindWalk(boolean alreadyInjured) {
        System.out.println("\nYou misstep in the dark. Your foot finds nothing where the floor should be.");
        System.out.println("You fall hard onto a sharp rock. Pain lances through you.");
        if (alreadyInjured) {
            System.out.println("The old injury and the new one together are too much.");
            System.out.println("You can barely stand. But the light is ahead. You crawl toward it.");
            return true;
        }
        player.injured = true;
        System.out.println("(Injury gained.)");
        return false;
    }

    void stage4b() {
        System.out.println("\nYou take the stairs up. They go on longer than they should.");
        System.out.println("Step after step after step. The air thins. Your legs burn.");
        System.out.println("You stop counting. The stairs seem endless.");
        System.out.println("\nYou're thirsty. Very thirsty.");
        if (player.canteenFilled) {
            System.out.println("You drink from the canteen. The water is warm but it helps.");
            player.canteenFilled = false;
            player.inventory.remove("Canteen (full)");
        } else if (player.inventory.has("Water bottle")) {
            System.out.println("You drink from the water bottle. It helps.");
            player.inventory.remove("Water bottle");
        } else {
            System.out.println("You have nothing to drink. You keep climbing, but your mouth is dry.");
            player.dehydrated = true;
        }

        System.out.println("\nAt the top, the stairs open into a wide room.");
        System.out.println("Artillery shells line the walls -- different eras, different wars.");
        System.out.println("Cannonballs sit in wooden crates. The air smells of old oil and metal.");
        ammunitionDepot();
    }

    void ammunitionDepot() {
        System.out.println("\n[1] The window room   [2] Deeper into the depot");

        if (UserInput.choice("1", "2").equals("1")) {
            windowRoom();
        } else {
            artilleryShootingArea();
        }
    }

    void windowRoom() {
        System.out.println("\nA side room, darker than the rest. On a table, a remote controller --");
        System.out.println("modern, sleek, out of place among all this old artillery.");
        System.out.println("It needs batteries.");

        if (player.inventory.has("Battery")) {
            System.out.println("\nYou have a battery. You slot it in.");
            player.inventory.remove("Battery");
            System.out.println("The remote hums to life. You press the button.");
            System.out.println("\nA section of the far wall shudders -- and a BLACKOUT WINDOW");
            System.out.println("slides open. Light floods in. You can see outside.");
            System.out.println("In the distance, a helicopter.");

            System.out.println("\n[1] Break the window   [2] Don't break it");
            if (UserInput.choice("1", "2").equals("1")) {
                if (player.hasGloves) {
                    System.out.println("\nYou smash the window with your gloved hands. The glass gives.");
                    System.out.println("You climb through, flare in hand, and signal the helicopter.");
                    System.out.println("\nThe rescuers have been trying to find you for days.");
                    endingThanks("Rescued by air.");
                } else if (player.hasBandages) {
                    System.out.println("\nYou smash the window. Glass cuts your hands -- but you have bandages.");
                    System.out.println("You bind them, climb through, and signal the helicopter.");
                    System.out.println("\nThe rescuers have been trying to find you for days.");
                    endingThanks("Rescued by air, hands bandaged.");
                } else {
                    System.out.println("\nYou smash the window. Glass cuts deep into your hands.");
                    System.out.println("You drop the flare. It rolls away, out of reach.");
                    System.out.println("You scream and jump, trying to get the helicopter's attention.");
                    System.out.println("It banks toward you -- and the ground gives way beneath your feet.");
                    death("The helicopter circled for hours. It never found you.");
                }
            } else {
                System.out.println("\nYou leave the window intact. The helicopter moves on.");
                artilleryShootingArea();
            }
        } else {
            System.out.println("\nNo batteries. The remote is dead weight. You leave it.");
            artilleryShootingArea();
        }
    }

    void artilleryShootingArea() {
        System.out.println("\nThe depot opens into a long room. Artillery pieces line the walls,");
        System.out.println("their barrels pointed at firing ports. Through the ports, a town.");
        System.out.println("Far below. Far away.");
        System.out.println("\n[1] Continue down the room   [2] Try to escape via the ports");
        if (UserInput.choice("1", "2").equals("1")) {
            officerRoom();
        } else {
            firingPortsEscape();
        }
    }

    void firingPortsEscape() {
        System.out.println("\nYou climb toward the nearest firing port. The drop is long.");
        System.out.println("You need rope. You need to be able to grip it.");
        if (player.dehydrated) {
            System.out.println("\nYou're too weak. Your grip fails. You fall.");
            death("The fall was longer than it should have been. No one found you.");
        } else if (!player.hasRope()) {
            System.out.println("\nYou have no rope. You try to climb anyway. You slip.");
            death("You fell. The town below never knew.");
        } else if (player.hasLongRope && player.hasGloves) {
            System.out.println("\nLong rope, gloved hands. You climb down clean.");
            System.out.println("A trail leads toward the town. You follow it.");
            System.out.println("\nThe rescuers have been trying to find you for days.");
            endingThanks("You reached the town. Alive.");
        } else {
            System.out.println("\nYou climb, but something goes wrong --");
            System.out.println("your hands burn, or the rope is too short, or both.");
            System.out.println("You fall hard onto a ledge. Pain. Blood.");
            if (player.hasBandages) {
                System.out.println("But you have bandages. You bind the wound and keep moving.");
                System.out.println("A trail leads toward the town. You follow it.");
                System.out.println("\nThe rescuers have been trying to find you for days.");
                endingThanks("Injured, but alive. You reached the town.");
            } else {
                death("You lay on the ground, unable to get back up. The town was so close.");
            }
        }
    }

    void officerRoom() {
        System.out.println("\nAt the end of the room, a door. Behind it, a small office.");
        System.out.println("A skeleton sits in a chair behind a desk, wearing an officer's uniform.");
        System.out.println("The rank is unreadable. On the desk, a letter.");
        System.out.println("\n[1] Examine the skeleton   [2] Leave");
        if (UserInput.choice("1", "2").equals("2")) {
            artilleryShootingArea();
            return;
        }

        System.out.println("\nYou approach the desk. The letter is old, the paper brittle.");
        System.out.println("You read it.");
        System.out.println("\n" + "-".repeat(50));
        System.out.println("To whoever finds this,");
        System.out.println();
        System.out.println("I was an officer and this was my post. I'm not anymore.");
        System.out.println("I'm just a man who found something he shouldn't have.");
        System.out.println("I'm a man that messed with something outside my understanding.");
        System.out.println();
        System.out.println("It was buried in the lower levels. An egg looking stone,");
        System.out.println("it had scales and it was warm. It hummed when I touched it.");
        System.out.println("I thought it was a machine, a relic or even a fossil.");
        System.out.println("I thought I could use it. I thought I could control it.");
        System.out.println();
        System.out.println("I was wrong. It doesn't let you die. Not really.");
        System.out.println("You die, and then you're back at the beginning, and no one else knows.");
        System.out.println("No one else remembers. Only you. Only me.");
        System.out.println();
        System.out.println("I've been here for years. Decades. I don't know how long anymore.");
        System.out.println("The days outside don't match the days in here.");
        System.out.println("I've watched the same sunrise a thousand times.");
        System.out.println("I've buried the same friends a thousand times.");
        System.out.println();
        System.out.println("I tried to destroy it. I tried to leave. I tried everything.");
        System.out.println("Nothing worked. Until I found the lever.");
        System.out.println();
        System.out.println("It's behind my chair. Pull it up. Up is off.");
        System.out.println("I pulled it up, and for the first time in years, I felt the hum stop.");
        System.out.println("I felt it end. I'm writing this now because I think it's over.");
        System.out.println("I think I'm free.");
        System.out.println();
        System.out.println("If you're reading this, and the hum is still there --");
        System.out.println("pull it up. Please. Never push it down.");
        System.out.println();
        System.out.println("I'm sorry for believing I could use something outside my understanding.");
        System.out.println("I'm sorry you're here.");
        System.out.println();
        System.out.println("-- Officer #### (the name is smudged beyond reading)");
        System.out.println("-".repeat(50));

        System.out.println("\nYou look at the officer again. The uniform is stiff with age.");
        System.out.println("Above the chair, the ceiling has cracked. Dust has settled on the officer's shoulders.");
        System.out.println("Something fell here. Once. A long time ago.");
        System.out.println("And behind the chair, half-buried under debris: a lever. It's pushed down.");
        System.out.println("\n[1] Pull the lever up   [2] Leave it");
        if (UserInput.choice("1", "2").equals("1")) {
            System.out.println("\nYou reach behind the chair and grip the lever. It's cold. It resists.");
            System.out.println("You pull it up.");
            System.out.println("\nThe hum stops. Not slowly -- all at once, like a held breath finally released.");
            System.out.println("The silence that follows is so complete it hurts.");
            System.out.println("The lever breaks in your hand. It's stuck in the up position now. Permanently.");
            state.loopDisabled = true;
            state.leverBroken = true;
            System.out.println("\nAbove you, the ceiling groans.");
            System.out.println("You step back into the artillery room. Behind you, the ceiling gives way.");
            System.out.println("When the dust clears, the doorway is gone. Sealed by rubble.");
            System.out.println("The room is gone. The officer is gone. But the hum is still stopped.");
        } else {
            System.out.println("\nYou leave the lever as it is. The hum continues.");
            System.out.println("You step back into the artillery room.");
        }
        artilleryShootingArea();
    }

    void death(String epitaph) {
        System.out.println("\n--- THE END ---");
        System.out.println("(" + epitaph + ")");
        if (state.loopDisabled) {
            if (state.diedSinceDisable) {
                System.out.println("\n(Thanks for playing.)");
                System.exit(0);
            } else {
                state.diedSinceDisable = true;
                state.onDeathLoop();
                System.out.println("\nYou feel as if you are in danger.");
                startLoop();
                return;
            }
        }
        state.onDeathLoop();
        startLoop();
    }

    void endingThanks(String epitaph) {
        System.out.println("\n--- THE END ---");
        System.out.println("(" + epitaph + ")");
        System.out.println("\n(Thanks for playing.)");
        System.exit(0);
    }

    void returnToTown() {
        System.out.println("\nYou turn your back on the cave and head back toward town.");
        System.out.println("The forest is quiet. Too quiet.");
        System.out.println("Somewhere behind you, something is left undisturbed.");
        System.out.println("\n--- THE END ---");
        System.out.println("(You survived. But you'll always wonder what you could have found.)");
        System.out.println("\n(Thanks for playing.)");
        System.exit(0);
    }

    void dragonEgg() {
        System.out.println("\nYou don't go in. Not yet.");
        System.out.println("Something glints at the edge of the cave mouth -- half-buried in moss.");
        System.out.println("You brush it clean. It's an egg. The size of your fist. Its shell is");
        System.out.println("covered in tiny scales, and it's warm. Warmer than it should be.");
        System.out.println("It hums, faintly, when you touch it.");
        System.out.println("\n[E] Take the egg   [Q] Leave it");
        if (UserInput.choice("E", "Q").equals("E")) {
            if (player.inventory.add("Dragon egg")) {
                player.hasDragonEgg = true;
                System.out.println("\nYou tuck the egg into your backpack. It hums against your side.");
            }
        } else {
            System.out.println("\nYou leave the egg where it lies. The forest is quiet.");
        }
        System.out.println("\nYou step into the cave.");
        enterCave();
    }
}
