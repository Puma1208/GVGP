package tracks;

import MaastCTS2.controller.IController;
import MaastCTS2.controller.MctsController;
import MaastCTS2.heuristics.states.IPlayoutEvaluation;
import MaastCTS2.move_selection.IMoveSelectionStrategy;
import MaastCTS2.playout.IPlayoutStrategy;
import MaastCTS2.selection.ISelectionStrategy;
import core.game.Game;
import core.game.GameDescription;
import core.game.Observation;
import core.game.StateObservation;
import core.vgdl.VGDLFactory;
import core.vgdl.VGDLParser;
import core.vgdl.VGDLRegistry;
import ontology.Types;

import java.awt.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class StoreToCsv {

    // Store one line as all information of the game

    // When analyzing data, don't forget to get the number of NPCs, etc.
    // Game Description data
    String gameName;
    String level;

    static String avatarType;
    static String nResources;
    static String nPortals;

    static String typesNPC;
    static String typesImmovable;
    static String typesPassive;
    static String interactionsWithAvatarTypes;

    static String terminationWinType;
    static String terminationWinLimit;
    static String terminationWinSprites;

    static String terminationLoseType;
    static String terminationLoseLimit;
    static String terminationLoseSprites;


    // Level description Data
    // Ration of how sparse or how filled the game is

    // State Observation Data
    static String blockSize;
    static String worldWidth;
    static String worldHeight;
    static String avatarX;
    static String avatarY;
    static String nGameResources;
    static String nAvatarResources;
    static String nNPC;
    static String nImmovableType;
    static String nMovableType;
    static String nPortalPositions;
    static String avatarActions;


    // Agent information (parameters, boolean, ...)
    String selectionStrategy; // ProgressiveHistory or OlUctSelection
    String c;
    String w;
    String playoutStrategy; // MastPlayout or NstPlayout or RandomPlayout
    String maxPlayoutDepth;
    String epsilon;
    String minNGramVisitCount;
    String maxNGramSize;
    String moveSelectionStrategy; // MaxAvgScore
    String playoutEvaluation; // GvgAiEvaluation should store them?
    String booleanInitBreadthFirst;
    String booleanNoveltyBasedPrunning;
    String booleanExploreLosses;
    String booleanKnowledgeBasedEval;
    String booleanTreeReuse;
    String treeReuseGamma; // double
    String maxNumSafetyChecks; // int
    String booleanAlswaysKB;
    String booleanNoTreeReeuseBFTI;

    public void addStringToGame(String data){

    }

    public void storeLevelDescription(){

    }
    public static void initCSV(){
        try (PrintWriter writer = new PrintWriter(new File("test.csv"))) {

            StringBuilder sb = new StringBuilder();

        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
    public static void storeGameToCsv(){
        // Store for one game played with the Game Description, Level Description, Agent Information and outcome
        // reset all information
        // Close the procedure when all information of all games are stored

    }

    public static void storeGameDescriptionData(String game){
        System.out.println("StoreToCsv line 119 " );
        VGDLFactory.GetInstance().init(); // This always first thing to do.
        VGDLRegistry.GetInstance().init();
        Game gameDescription = new VGDLParser().parseGame(game);

        // Sprite data & interaction data (to save time by making more loops)
        int avatarIndex = VGDLRegistry.GetInstance().getRegisteredSpriteValue("avatar");

        ArrayList<String> typesNPCList = new ArrayList<>();
        ArrayList<String> typesImmovableList = new ArrayList<>();
        ArrayList<String> typesPassiveList = new ArrayList<>();
        int resources = 0; int portals = 0;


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
                        }
                    }
                    if (gameDescription.getInteractionData(typeSprite, avatarIndex) != null) {
                        for (GameDescription.InteractionData interaction : gameDescription.getInteractionData(typeSprite, avatarIndex)) {
                            interactionWithAvatar.add(interaction.type);
                        }
                    }
                    if (sprite.isNPC) {
                        typesNPCList.add(sprite.type);
                    } else if (sprite.isResource) {
                        resources += 1;
                    } else if (sprite.isPortal) {
                        portals += 1;
                    } else if (sprite.isStatic) {
                        typesImmovableList.add(sprite.type);
                    }
                }
            }
        }
        typesNPC = listToString(typesNPCList, " ");
        typesImmovable= listToString(typesImmovableList, " ");
        typesPassive = listToString(typesPassiveList, " ");
        interactionsWithAvatarTypes = listToString(interactionWithAvatar, " ");
        nResources = String.valueOf(resources);
        nPortals = String.valueOf(portals);

        // Termination Data
        ArrayList<String> winTerminationType = new ArrayList<>();
        ArrayList<String> winTerminationLimit = new ArrayList<>();
        ArrayList<String> winTerminationSprites = new ArrayList<>();
        ArrayList<String> loseTerminationType = new ArrayList<>();
        ArrayList<String> loseTerminationLimit = new ArrayList<>();
        ArrayList<String> loseTerminationSprites = new ArrayList<>();
        for(GameDescription.TerminationData termination: gameDescription.getTerminationData()){
            if(termination.win.toLowerCase()=="true"){
                winTerminationType.add(termination.type);
                winTerminationLimit.add(String.valueOf(termination.limit));
                winTerminationSprites.add(StoreToCsv.listToString(termination.sprites, "-"));
            }else{
                loseTerminationType.add(termination.type);
                loseTerminationLimit.add(String.valueOf(termination.limit));
                loseTerminationSprites.add(StoreToCsv.listToString(termination.sprites, "-"));
            }
        }

        terminationWinType = listToString(winTerminationType, " ");
        terminationWinLimit = listToString(winTerminationLimit, " ");
        terminationWinSprites = listToString(winTerminationSprites, " ");
        terminationLoseType = listToString(loseTerminationType, " ");
        terminationLoseLimit = listToString(loseTerminationLimit, " ");
        terminationLoseSprites = listToString(loseTerminationSprites, " ");

    }

    // Information available to the agent
    public static void storeStateObservationData(StateObservation so)throws NullPointerException{

        blockSize = String.valueOf(so.getBlockSize());
        worldWidth = String.valueOf(so.getWorldDimension().getWidth());
        worldHeight = String.valueOf(so.getWorldDimension().getHeight());
        avatarX = String.valueOf(so.getAvatarPosition().x);
        avatarY = String.valueOf(so.getAvatarPosition().y);

        // Might be null :')

        nImmovableType = String.valueOf(so.getImmovablePositions().length);
        nGameResources = String.valueOf(so.getResourcesPositions().length);
        nAvatarResources = String.valueOf(so.getAvatarResources());
        nNPC = String.valueOf(so.getNPCPositions().length);
        nImmovableType = String.valueOf(so.getImmovablePositions().length);
        // Those are the types not the positions => should go inside to get the same number type or category
        System.out.println("StoreToCSV line 232 " + so.getImmovablePositions().length);
        nMovableType = String.valueOf(so.getMovablePositions().length);
        nPortalPositions = String.valueOf(so.getPortalsPositions().length);

        // Check the actions the agent can do
        ArrayList<Types.ACTIONS> avatarActionsList = so.getAvailableActions();
        List<String> avatarActionsStrings = avatarActionsList.stream()
                .map(object -> Objects.toString(object, null))
                .collect(Collectors.toList());
        avatarActions = listToString(avatarActionsStrings, " ");
    }

    public void storeAgentData(ISelectionStrategy selectionStrategy, IPlayoutStrategy playoutStrategy,
                               IMoveSelectionStrategy moveSelectionStrategy, IPlayoutEvaluation playoutEval,
                               boolean initBreadthFirst, boolean noveltyBasedPruning, boolean exploreLosses,
                               boolean knowledgeBasedEval, boolean treeReuse,
                               double treeReuseGamma, int maxNumSafetyChecks, boolean alwaysKB, boolean noTreeReuseBFTI){

        this.selectionStrategy = selectionStrategy.getName();
        List<String> paramsNameSelectionStrategy = new ArrayList<>();
        paramsNameSelectionStrategy.add("c"); paramsNameSelectionStrategy.add("w");
        List<String> parametersSelectionStrategy = getFromConfigDataString(selectionStrategy.getConfigDataString(), paramsNameSelectionStrategy);
        this.c = parametersSelectionStrategy.get(paramsNameSelectionStrategy.indexOf("c"));
        this.w = parametersSelectionStrategy.get(paramsNameSelectionStrategy.indexOf("w"));

        this.playoutStrategy = playoutStrategy.getName();
        // Find maxPlayoutDepth, epsilon, maxNGramSize, minNGramVisitCount
        List<String> paramsNamePlayoutStrategy = new ArrayList<>();
        paramsNamePlayoutStrategy.add("maxPlayoutDepth"); paramsNamePlayoutStrategy.add("epsilon");
        paramsNamePlayoutStrategy.add("maxNGramSize"); paramsNamePlayoutStrategy.add("minNGramVisitCount");
        List<String> paramsPlayoutStrategy = getFromConfigDataString(playoutStrategy.getConfigDataString(), paramsNamePlayoutStrategy);
        this.maxPlayoutDepth = paramsPlayoutStrategy.get(paramsNamePlayoutStrategy.indexOf("maxPlayoutDepth"));
        this.epsilon = paramsPlayoutStrategy.get(paramsNamePlayoutStrategy.indexOf("epsilon"));
        this.maxNGramSize = paramsPlayoutStrategy.get(paramsNamePlayoutStrategy.indexOf("maxNGramSize"));
        this.minNGramVisitCount = paramsPlayoutStrategy.get(paramsNamePlayoutStrategy.indexOf("minNGramVisitCount"));

        this.moveSelectionStrategy = moveSelectionStrategy.getName();
        this.playoutEvaluation = playoutEval.getName();

        this.booleanInitBreadthFirst = String.valueOf(initBreadthFirst);
        this.booleanNoveltyBasedPrunning = String.valueOf(noveltyBasedPruning);
        this.booleanExploreLosses = String.valueOf(exploreLosses);
        this.booleanKnowledgeBasedEval = String.valueOf(knowledgeBasedEval);
        this.booleanTreeReuse = String.valueOf(treeReuse);
        this.booleanAlswaysKB = String.valueOf(alwaysKB);
        this.booleanNoTreeReeuseBFTI = String.valueOf(noTreeReuseBFTI);

        this.treeReuseGamma = String.valueOf(treeReuseGamma);
        this.maxNumSafetyChecks = String.valueOf(maxNumSafetyChecks);

    }

    public static String listToString(List<String> list, String delimiter){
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

    /**
        @param extractFrom a string containing the name of variables and the corresponding values
        @param valueToExtract a string corresponding the variable of which we want to get the value of
        @return the double value of the variable contained in the string extractFrom
     */
    public static double getFromString(String extractFrom, String valueToExtract){
        if(extractFrom.contains(valueToExtract)){
            int intString = extractFrom.indexOf(valueToExtract);
            int equalIndex = extractFrom.indexOf('=', intString);
            int nextComma = extractFrom.indexOf(", ", equalIndex);
            if(intString != -1 && equalIndex != -1 && nextComma!=-1){
                return Double.parseDouble(extractFrom.substring(equalIndex+1, nextComma));
            }else{
                return Double.parseDouble(extractFrom.substring(equalIndex+1));
            }
        }
        else return Double.NEGATIVE_INFINITY;

    }

    public static String getFromStringAsDouble(String extractFrom, String variableName){
        if(extractFrom.contains(variableName)){
            int intString = extractFrom.indexOf(variableName);
            int equalIndex = extractFrom.indexOf('=', intString);
            int nextComma = extractFrom.indexOf(", ", equalIndex);
            if(intString != -1 && equalIndex != -1 && nextComma!=-1){
                return String.valueOf(Double.parseDouble(extractFrom.substring(equalIndex+1, nextComma)));
            }else{
                return String.valueOf(Double.parseDouble(extractFrom.substring(equalIndex+1)));
            }
        }
        else return "null";
    }


    public static List<String> getFromConfigDataString(String extractFrom, List<String> strings){
        System.out.println("String: " + extractFrom);
        List<String> values = new ArrayList<>();
        for(String s: strings){
            values.add(getFromStringAsDouble(extractFrom, s));
        }
        return values;
    }
    

    //public static String getLengthAsString(ArrayList<Observation>[] observations){
    //    if(observations == null) return String.valueOf(0);
    //    else
    //        observations
    //        for(Observation observation: observations){
    //            // CHECK AGAIN WEHTHER THE INDEPENDENT ELEMENTS ARE TYPES ETC
    //        }
    //
    //}
}
