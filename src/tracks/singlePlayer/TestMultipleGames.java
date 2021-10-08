package tracks.singlePlayer;

import MaastCTS2.heuristics.states.GvgAiEvaluation;
import MaastCTS2.move_selection.MaxAvgScore;
import MaastCTS2.playout.MastPlayout;
import MaastCTS2.playout.NstPlayout;
import MaastCTS2.playout.RandomPlayout;
import MaastCTS2.selection.ISelectionStrategy;
import MaastCTS2.selection.ol.OlUctSelection;
import MaastCTS2.selection.ol.ProgressiveHistory;
import core.game.Game;
import core.game.GameDescription;
import core.vgdl.VGDLFactory;
import core.vgdl.VGDLParser;
import core.vgdl.VGDLRegistry;
import tools.Utils;
import tracks.ArcadeMachine;

import java.util.ArrayList;
import java.util.Random;
import java.util.stream.IntStream;

public class TestMultipleGames {
    public static void main(String[] args){

        String spGamesCollections = "examples/all_games_sp.csv";
        String[][] games  = Utils.readGames(spGamesCollections);

        String MaastCTS = "MaastCTS2.Agent";

        boolean visuals = false;
        int seed = new Random().nextInt();
        int gameIdx = 21;
        int levelIdx = 1;
        String gameName = games[gameIdx][1];
        String game = games[gameIdx][0];
        String level1 = game.replace(gameName, gameName + "_lvl" + levelIdx);

        String recordActionsFile = null;
        System.out.println("Games[0] = " + games[gameIdx][0]);
        System.out.println("Games[1] = " + games[gameIdx][1]);
        storeGameData(game);

        ArcadeMachine.runOneGame(game, level1, true, MaastCTS, recordActionsFile, seed, 0);


        // For running all games
        /*int[] levels = IntStream.range(0, 4).toArray();

        for(String[] game: games){
            // Store information about the game to the CSV file

            for(int level : levels){
                String gameName =  game[1];
                String gamePath = game[0];
                String level1 = gamePath.replace(gameName, gameName + "_lvl" + level);

                String recordAction = null;

                // Set to how many times the level should be played
                // Store which level it is


                ArcadeMachine.runOneGame(gamePath, level1, false, MaastCTS, recordAction, seed, 0);
                VGDLParser parser = new VGDLParser();
                Game gameDescription = parser.parseGame(game[0]);
                for(GameDescription.SpriteData spriteData: gameDescription.getSpriteData()) {
                    System.out.println(spriteData.type);
                    System.out.println("Sprite data = " + spriteData.name + " and type " + spriteData.type);

                }
            }
        }*/
    }

    public static void storeGameData(String game){

        //VGDLParser parser = new VGDLParser();
        //Game gameDescription = parser.parseGame(game);
        VGDLFactory.GetInstance().init(); // This always first thing to do.
        VGDLRegistry.GetInstance().init();
        Game gameDescription = new VGDLParser().parseGame(game);
        //gameDescription.buildLevel(level_file, randomSeed);

        int avatarIndex = VGDLRegistry.GetInstance().getRegisteredSpriteValue("avatar");

        // Sprite Data & Interaction Data
        String avatarType;
        ArrayList<String> typesNPC = new ArrayList<>();
        int resources = 0;
        int portals = 0;
        ArrayList<String> typesImmovable = new ArrayList<>();
        ArrayList<String> typesPassive = new ArrayList<>();

        ArrayList<String> interactionWithAvatar = new ArrayList<>();

        for(GameDescription.SpriteData sprite: gameDescription.getSpriteData()) {
            // check interaction with all the sprites
            // Check whether the interaction happens with the goal => the sprite is killed but he wins the game!
            if (sprite.isAvatar) {
                avatarType = sprite.type;
                // If the avatar has interaction with itself (?) to not check it twice (NECESSARY?)
                if (gameDescription.getInteractionData(avatarIndex, avatarIndex) != null) {
                    for (GameDescription.InteractionData interaction : gameDescription.getInteractionData(avatarIndex, avatarIndex)) {
                        interactionWithAvatar.add(interaction.type);
                    }
                } else {
                    // Interaction Data
                    // Interactions of the Avatar and other possible sprite(s)
                    int typeSprite = VGDLRegistry.GetInstance().getRegisteredSpriteValue(sprite.name);
                    if (gameDescription.getInteractionData(avatarIndex, typeSprite) != null) {
                        for (GameDescription.InteractionData interaction : gameDescription.getInteractionData(avatarIndex, typeSprite)) {
                            interactionWithAvatar.add(interaction.type);
                            System.out.println("Interaction between avatar and sprite " + VGDLRegistry.GetInstance().getRegisteredSpriteKey(typeSprite) + " => " + interaction.type);
                        }
                    }
                    if (gameDescription.getInteractionData(typeSprite, avatarIndex) != null) {
                        for (GameDescription.InteractionData interaction : gameDescription.getInteractionData(typeSprite, avatarIndex)) {
                            interactionWithAvatar.add(interaction.type);
                            System.out.println("Interaction between sprite and avatar " + VGDLRegistry.GetInstance().getRegisteredSpriteKey(typeSprite) + " => " + interaction.type);
                        }
                    }
                    if (sprite.isNPC) {
                        typesNPC.add(sprite.type);
                    } else if (sprite.isResource) {
                        resources += 1;
                    } else if (sprite.isPortal) {
                        portals += 1;
                    } else if (sprite.isStatic) {
                        typesImmovable.add(sprite.type);
                    }
                }
            }
        }

        String typesNPCString = listToString(typesNPC, " ");
        String typesImmovableString = listToString(typesImmovable, " ");
        String typesPassiveString = listToString(typesPassive, " ");
        String interactionsTypes = listToString(interactionWithAvatar, " ");

        // Termination Data
        ArrayList<String> winTerminationType = new ArrayList<>();
        ArrayList<String> winTerminationLimit = new ArrayList<>();
        ArrayList<String> winTerminationAvatar = new ArrayList<>();
        ArrayList<String> loseTerminationType = new ArrayList<>();
        ArrayList<String> loseTerminationLimit = new ArrayList<>();
        ArrayList<String> loseTerminationAvatar = new ArrayList<>();

        for(GameDescription.TerminationData termination: gameDescription.getTerminationData()){
            if(termination.win.toLowerCase()=="true"){
                winTerminationType.add(termination.type);
                winTerminationLimit.add(String.valueOf(termination.limit));
                winTerminationAvatar.add(listToString(termination.sprites, "-"));
            }else{
                loseTerminationType.add(termination.type);
                loseTerminationLimit.add(String.valueOf(termination.limit));
                loseTerminationAvatar.add(listToString(termination.sprites, "-"));
            }
        }

        String winTerminationTypeStr = listToString(winTerminationType, " ");
        String winTerminationLimitStr = listToString(winTerminationLimit, " ");
        String winTerminationAvatarStr = listToString(winTerminationAvatar, " ");

        String looseTerminationTypeStr = listToString(loseTerminationType, " ");
        String looseTerminationLimitStr = listToString(loseTerminationLimit, " ");
        String looseTerminationAvatarStr = listToString(loseTerminationAvatar, " ");
    }

    public static String listToString(ArrayList<String> list, String delimiter){
        StringBuilder s = new StringBuilder("[");
        for(String el:list){
            s.append(el).append(delimiter);
        }

        String listAsString = s.toString();
        // remove last comma
        if(listAsString.length()>0){
            listAsString = listAsString.substring(0, listAsString.length()-1);
            listAsString = listAsString + "]";
        }
        return listAsString;
    }
    /*       %%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%
         Create in a loop the corresponding controllers
         "Default"
         Initialise agents and play the games accordingly*/
    // Create the MCTS controller and create the agent

    /*
    double c = 0.6; // 0 < c < 2.0 (pretty high)
    double w = 1.0; // 0 < W < 2.0 (can be higher)
    ProgressiveHistory progressiveHistory = new ProgressiveHistory(c, w);
    OlUctSelection olUCTselection = new OlUctSelection(c);

    int maxPlayoutDepth = 10;
    double epsilon = 0.5;
    double minNGramVisitCount = 7.0; // 1.0 <= minG < 10
    int maxNGramSize = 3; // 1 < max <= 4

    MastPlayout mastPlayout = new MastPlayout(maxPlayoutDepth, epsilon);
    NstPlayout nstPlayout = new NstPlayout(maxPlayoutDepth, epsilon, minNGramVisitCount, maxNGramSize);
    RandomPlayout randomPlayout = new RandomPlayout(maxPlayoutDepth);

    // No parameter to change
    MaxAvgScore maxAvgScore = new MaxAvgScore();

    GvgAiEvaluation gvgAiEvaluation = new GvgAiEvaluation();

    boolean initBFS = false;
    boolean novetlyBasedPruning = false;
    boolean exploreLosses = false;
    boolean knowledgeBasedEval = false;
    //boolean treeReuse = true;
    boolean alwaysKB = false;
    boolean noTreeReuseBFTI = false;

    double treeReuseGamma = 0.6;
    int maxNumSafetyChecks = 3;


        %%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%
        */
}
