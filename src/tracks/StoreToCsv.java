package tracks;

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

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class StoreToCsv {

    // Store one line as all information of the game
    final static String[] firstLine = {"gamePath", "gameName", "gameLevel",
    "avatarType", "nResources", "nPortals", "typesNPC", "namesNPC", "typesImmovable", "namesImmovable", "typesPassive", "namesPassive", "interactionsWithAvatarTypes",
    "terminationWinType", "terminationWinLimit", "terminationWinSprites", "terminationLoseType", "terminationLoseLimit", "terminationLoseSprites",

    "blockSize", "worldWidth", "worldHeight", "normalzedWidth", "normalizedHeight", "avatarX", "avatarY",
    "nImmovableNames", "nImmovableAmount", "nMovableNames", "nMovableAmount", "nResourcesNames", "nResourcesAmount", "nPortalsNames",
    "nPortalsAmount", "avatarActions",

    "victory", "score", "timestep"
    };
    final static String csvFirstLine = firstLineCsv();

    // When analyzing data, don't forget to get the number of NPCs, etc.
    static String gamePath;
    static String gameName;
    static int gameLevel;

    // Agent information (parameters, boolean, ...) => can be the title of the CSV to save time/space since changed only later
    private static String selectionStrategy; // ProgressiveHistory or OlUctSelection
    private static String c; // double
    private static String w; // double
    private static String playoutStrategy; // MastPlayout or NstPlayout or RandomPlayout
    private static String maxPlayoutDepth; // int
    private static String epsilon; // double
    private static String minNGramVisitCount; // double
    private static String maxNGramSize; // int
    private static String moveSelectionStrategy; // MaxAvgScore
    private static String playoutEvaluation; // GvgAiEvaluation should store them?
    private static String booleanInitBreadthFirst;
    private static String booleanNoveltyBasedPrunning;
    private static String booleanExploreLosses;
    private static String booleanKnowledgeBasedEval;
    private static String booleanTreeReuse;
    private static String treeReuseGamma; // double
    private static String maxNumSafetyChecks; // int
    private static String booleanAlwaysKB;
    private static String booleanNoTreeReeuseBFTI;

    // Game Description data
    static String avatarType;
    static int nResources;
    static int nPortals;

    // Lists
    static String typesNPC;
    static String namesNPC;
    static String typesImmovable;
    static String namesImmovable;
    static String typesPassive;
    static String namesPassive;
    static String interactionsWithAvatarTypes;

    static String terminationWinType;
    static String terminationWinLimit;
    static String terminationWinSprites;

    static String terminationLoseType;
    static String terminationLoseLimit;
    static String terminationLoseSprites;


    // State Observation Data
    static int blockSize;
    static double worldWidth;
    static double worldHeight;
    static double normalizedWidth;
    static double normalizedHeight;
    static double avatarX;
    static double avatarY;

    static String nImmovableNames; // The type of the immovable object
    static String nImmovableAmount; // The corresponding number of that object
    static String nMovableNames;
    static String nMovableAmount;
    static String nResourcesNames;
    static String nResourcesAmount;
    static String nPortalsNames;
    static String nPortalsAmount;
    static String avatarActions;

    // Results
    static double victory;
    static double score;
    static double timestep;

    public static String firstLineCsv(){
        StringBuilder sb = new StringBuilder("");
        for(String columnTitle: firstLine){
            sb.append(columnTitle + ", ");
        }
        String columnsTitle = sb.toString();
        columnsTitle = columnsTitle.substring(0, columnsTitle.length()-1);
        return columnsTitle;
    }

    // Sets the title of the game as the agent's parameters
    public static void titleCSV(){
        StringBuilder title = new StringBuilder();
        title.append(selectionStrategy + ", " + c + ", " + w + ", ");
        title.append(playoutStrategy+", "+maxPlayoutDepth+", "+epsilon+", "+minNGramVisitCount+", "+maxNGramSize+", ");
        title.append(moveSelectionStrategy+", "+playoutEvaluation+", ");
        title.append(booleanInitBreadthFirst+", "+booleanNoveltyBasedPrunning+", "+booleanExploreLosses+", "+booleanKnowledgeBasedEval+", "+booleanTreeReuse);
        title.append(treeReuseGamma+", "+maxNumSafetyChecks+", ");
        title.append(booleanAlwaysKB+", "+booleanNoTreeReeuseBFTI);
    }

    // First column => Game name and the Second the level
    // Game Description data
    // State Observation data
    // Last the results
    public void gameDataString(){
        StringBuilder sb = new StringBuilder("");
        sb.append(gamePath + ", " + gameName + ", " + gameLevel+", ");
        sb.append(avatarType+", "+nResources+", "+nPortals+", "+typesNPC+", "+namesNPC+", "+typesImmovable+", "+namesImmovable+", "+typesPassive+", "+namesPassive+", "+interactionsWithAvatarTypes+", "+
                terminationWinType+", "+terminationWinLimit+", "+terminationWinSprites+", "+terminationLoseType+", "+terminationLoseLimit+", "+terminationLoseSprites+", ");
        sb.append(blockSize+", "+worldWidth+", "+worldHeight+", "+normalizedWidth+", "+normalizedHeight+", "+avatarX+", "+avatarY+", "+
                nImmovableNames+", "+nImmovableAmount+", "+nMovableNames+", "+nMovableAmount+", "+nResourcesNames+", "+nResourcesAmount+", "+
                nPortalsNames+", "+nPortalsAmount+", "+avatarActions+", ");
        sb.append(victory+", "+score+", "+timestep);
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

        // In the right order perform the operation => when each variables should be stored with some specific methods
    }

    public static void gameId(String path, String name, int level){
        gamePath = path;
        gameName = name;
        gameLevel = level;
    }
    public static void storeGameDescriptionData(String game){
        VGDLFactory.GetInstance().init(); // This always first thing to do.
        VGDLRegistry.GetInstance().init();
        Game gameDescription = new VGDLParser().parseGame(game);

        // Sprite data & interaction data (to save time by making more loops)
        int avatarIndex = VGDLRegistry.GetInstance().getRegisteredSpriteValue("avatar");

        ArrayList<String> typesNPCList = new ArrayList<>();
        ArrayList<String> namesNPCList = new ArrayList<>();
        ArrayList<String> typesImmovableList = new ArrayList<>();
        ArrayList<String> namesImmovableList = new ArrayList<>();
        ArrayList<String> typesPassiveList = new ArrayList<>();
        ArrayList<String> namesPassiveList = new ArrayList<>();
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
                        namesNPCList.add(sprite.name);
                    } else if (sprite.isResource) {
                        resources += 1;
                    } else if (sprite.isPortal) {
                        portals += 1;
                    } else if (sprite.isStatic) {
                        typesImmovableList.add(sprite.type);
                        namesImmovableList.add(sprite.name);
                    }else{
                        typesPassiveList.add(sprite.type);
                        namesPassiveList.add(sprite.name);
                    }
                }
            }
        }
        typesNPC = listToString(typesNPCList, " ");
        namesNPC = listToString(namesNPCList, " ");
        typesImmovable = listToString(typesImmovableList, " ");
        namesImmovable = listToString(namesImmovableList, " ");
        typesPassive = listToString(typesPassiveList, " ");
        namesPassive = listToString(namesPassiveList, " ");
        interactionsWithAvatarTypes = listToString(interactionWithAvatar, " ");
        nResources = resources;
        nPortals = portals;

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
    public static void storeStateObservationData(StateObservation so){

        blockSize = so.getBlockSize();
        worldWidth = so.getWorldDimension().getWidth();
        worldHeight = so.getWorldDimension().getHeight();
        normalizedWidth = so.getWorldDimension().getWidth()/so.getBlockSize();
        normalizedHeight = so.getWorldDimension().getHeight()/so.getBlockSize();

        avatarX = so.getAvatarPosition().x;
        avatarY = so.getAvatarPosition().y;

        String[] immovableNamesAmounts = storeFromObservation(so.getImmovablePositions());
        nImmovableNames = immovableNamesAmounts[0];
        nImmovableAmount=immovableNamesAmounts[1];

        String[] movableNamesAmounts = storeFromObservation(so.getMovablePositions());
        nMovableNames = movableNamesAmounts[0];
        nMovableAmount = movableNamesAmounts[1];

        String[] resourcesNamesAmounts = storeFromObservation(so.getResourcesPositions());
        nResourcesNames = resourcesNamesAmounts[0];
        nResourcesAmount = resourcesNamesAmounts[1];

        String[] portalsNamesAmounts = storeFromObservation(so.getPortalsPositions());
        nPortalsNames = portalsNamesAmounts[0];
        nPortalsAmount = portalsNamesAmounts[1];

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
        this.booleanAlwaysKB = String.valueOf(alwaysKB);
        this.booleanNoTreeReeuseBFTI = String.valueOf(noTreeReuseBFTI);

        this.treeReuseGamma = String.valueOf(treeReuseGamma);
        this.maxNumSafetyChecks = String.valueOf(maxNumSafetyChecks);

    }

    // From the Immovables, Movables, Resources and Portals the way to store the names and the corresponding amounts
    public static String[] storeFromObservation(ArrayList<Observation>[] observations){
        if(observations==null) observations = new ArrayList[0];
        List<String> spriteNames = new ArrayList<>();
        List<String> spritesAmount = new ArrayList<>();
        for(ArrayList<Observation> observation: observations){
            int iTypeSprite = observation.get(0).itype;
            spriteNames.add(VGDLRegistry.GetInstance().getRegisteredSpriteKey(iTypeSprite));
            spritesAmount.add(String.valueOf(observation.size()));
        }
        String[] spriteNamesAmounts = {listToString(spriteNames, " "), listToString(spritesAmount, " ")};
        return spriteNamesAmounts;
    }


    public static String listToString(List<String> list, String delimiter){
        if(list == null) list = new ArrayList<>();
        StringBuilder s = new StringBuilder("[");
        for(String el:list){
            s.append(el).append(delimiter);
        }

        String listAsString = s.toString();
        // remove last comma
        if(listAsString.length()>1){
            listAsString = listAsString.substring(0, listAsString.length()-1);
        }
        listAsString = listAsString + "]";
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
}
