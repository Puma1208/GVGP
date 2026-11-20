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

    // Folder where result CSVs are written, relative to the working directory (project root)
    private static final String OUTPUT_DIR = "AgentTry";

    private static File gameFile;
    private static PrintWriter writer;
    public static String csvTitle;
    final static String csvFirstLine = firstLineCsv();
    private static StringBuilder agentGames;
    private static String oneGameData;
    // Store one line as all information of the game
    public static String[] firstLine;

    // Game ID
    static String gamePath;
    static String gameName;
    static int gameLevel;

    // Agent information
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
    // Lists
    static String typesNPC;
    static String namesNPC;
    static String typesImmovable;
    static String namesImmovable;
    static String typesPassive;
    static String namesPassive;
    static String typesPortals;
    static String namesPortals;
    static String typesResources;
    static String namesResources;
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
    static double timeStep;

    // Boolean to reset the StateObservation for each level
    public static boolean agentDataNull = true;
    public static boolean resetStateObservation = true;

    public static PrintWriter getCsvWriter(){  return writer;  }
    public static void setCsvWriterNull(){  writer = null;  }

    // Sets the title of the game as the agent's parameters
    public static void titleCSV(){
        StringBuilder title = new StringBuilder();
        title.append(gameName + ", ");
        title.append(selectionStrategy + ", " + c + ", " + w + ", ");
        title.append(playoutStrategy+", "+maxPlayoutDepth+", "+epsilon+", "+minNGramVisitCount+", "+maxNGramSize+", ");
        title.append(moveSelectionStrategy+", "+playoutEvaluation+", ");
        title.append(booleanInitBreadthFirst+", "+booleanNoveltyBasedPrunning+", "+booleanExploreLosses+", "+booleanKnowledgeBasedEval+", "+booleanTreeReuse + ", ");
        title.append(treeReuseGamma+", "+maxNumSafetyChecks+", ");
        title.append(booleanAlwaysKB+", "+booleanNoTreeReeuseBFTI);
        csvTitle = title.toString();
    }

    public static String firstLineCsv(){
        firstLine = new String[]{"gamePath", "gameName", "gameLevel",
                "avatarType", "typesNPC", "namesNPC", "typesImmovable", "namesImmovable", "typesPassive", "namesPassive",
                "typesPortals", "namesPortals", "typesResources", "namesResources","interactionsWithAvatarTypes",
                "terminationWinType", "terminationWinLimit", "terminationWinSprites", "terminationLoseType", "terminationLoseLimit", "terminationLoseSprites",

                "blockSize", "worldWidth", "worldHeight", "normalzedWidth", "normalizedHeight", "avatarX", "avatarY",
                "nImmovableNames", "nImmovableAmount", "nMovableNames", "nMovableAmount", "nResourcesNames", "nResourcesAmount", "nPortalsNames",
                "nPortalsAmount", "avatarActions",

                "victory", "score", "timeStep"
        };
        StringBuilder sb = new StringBuilder("");
        for(String columnTitle: firstLine){
            sb.append(columnTitle + ", ");
        }
        String columnsTitle = sb.toString();
        columnsTitle = columnsTitle.substring(0, columnsTitle.length()-1);
        return columnsTitle;
    }

    public static void initCSV(){
        try {
            titleCSV();
            File outputDir = new File(OUTPUT_DIR);
            outputDir.mkdirs();
            gameFile = new File(outputDir, csvTitle + ".csv");
            writer = new PrintWriter(gameFile);
            agentGames = new StringBuilder();
            agentGames.append(csvFirstLine);
            agentGames.append("\n");
            oneGameData = new String();
        } catch (FileNotFoundException e) {
            // Stop right away: otherwise the games run and their results are lost in closeCSV()
            throw new IllegalStateException(
                    "Could not create results file " + gameFile.getAbsolutePath(), e);
        }
    }
    public static void closeCSV(){
        writer.write(agentGames.toString());
        writer.close();
        writer = null;
    }

    public static void storeOneGameString(){
        StringBuilder oneGame = new StringBuilder("");
        oneGame.append(gamePath + ", " + gameName + ", " + gameLevel+", ");
        oneGame.append(avatarType+", "+typesNPC+", "+namesNPC+", "+typesImmovable+", "+namesImmovable+", "+typesPassive+", "+namesPassive+", "+
                typesPortals+", "+namesPortals+", "+typesResources+", "+namesResources+", "+interactionsWithAvatarTypes+", "+
                terminationWinType+", "+terminationWinLimit+", "+terminationWinSprites+", "+terminationLoseType+", "+terminationLoseLimit+", "+terminationLoseSprites+", ");
        oneGame.append(blockSize+", "+worldWidth+", "+worldHeight+", "+normalizedWidth+", "+normalizedHeight+", "+avatarX+", "+avatarY+", "+
                nImmovableNames+", "+nImmovableAmount+", "+nMovableNames+", "+nMovableAmount+", "+nResourcesNames+", "+nResourcesAmount+", "+
                nPortalsNames+", "+nPortalsAmount+", "+avatarActions+", ");
        oneGame.append(victory+", "+score+", "+timeStep);
        oneGameData = oneGame.toString();
        agentGames.append(oneGameData);
        agentGames.append("\n");
        oneGameData = new String();
    }

    public static void storeAgentData(ISelectionStrategy selectStrategy, IPlayoutStrategy playStrategy,
                                      IMoveSelectionStrategy moveSelectStrategy, IPlayoutEvaluation playoutEval,
                                      boolean initBreadthFirst, boolean noveltyBasedPruning, boolean exploreLosses,
                                      boolean knowledgeBasedEval, boolean treeReuse,
                                      double treeReuseGammaParam, int maxNumSafetyChecksParam, boolean alwaysKB, boolean noTreeReuseBFTI){

        selectionStrategy = selectStrategy.getName();
        List<String> paramsNameSelectionStrategy = new ArrayList<>();
        paramsNameSelectionStrategy.add("c"); paramsNameSelectionStrategy.add("w");
        List<String> parametersSelectionStrategy = getFromConfigDataString(selectStrategy.getConfigDataString(), paramsNameSelectionStrategy);
        c = parametersSelectionStrategy.get(paramsNameSelectionStrategy.indexOf("c"));
        w = parametersSelectionStrategy.get(paramsNameSelectionStrategy.indexOf("w"));

        playoutStrategy = playStrategy.getName();
        List<String> paramsNamePlayoutStrategy = new ArrayList<>();
        paramsNamePlayoutStrategy.add("maxPlayoutDepth"); paramsNamePlayoutStrategy.add("epsilon");
        paramsNamePlayoutStrategy.add("n"); paramsNamePlayoutStrategy.add("k");
        List<String> paramsPlayoutStrategy = getFromConfigDataString(playStrategy.getConfigDataString(), paramsNamePlayoutStrategy);
        maxPlayoutDepth = paramsPlayoutStrategy.get(paramsNamePlayoutStrategy.indexOf("maxPlayoutDepth"));
        epsilon = paramsPlayoutStrategy.get(paramsNamePlayoutStrategy.indexOf("epsilon"));
        maxNGramSize = paramsPlayoutStrategy.get(paramsNamePlayoutStrategy.indexOf("n"));
        minNGramVisitCount = paramsPlayoutStrategy.get(paramsNamePlayoutStrategy.indexOf("k"));

        moveSelectionStrategy = moveSelectStrategy.getName();
        playoutEvaluation = playoutEval.getName();

        booleanInitBreadthFirst = String.valueOf(initBreadthFirst);
        booleanNoveltyBasedPrunning = String.valueOf(noveltyBasedPruning);
        booleanExploreLosses = String.valueOf(exploreLosses);
        booleanKnowledgeBasedEval = String.valueOf(knowledgeBasedEval);
        booleanTreeReuse = String.valueOf(treeReuse);
        booleanAlwaysKB = String.valueOf(alwaysKB);
        booleanNoTreeReeuseBFTI = String.valueOf(noTreeReuseBFTI);

        treeReuseGamma = String.valueOf(treeReuseGammaParam);
        maxNumSafetyChecks = String.valueOf(maxNumSafetyChecksParam);
        titleCSV();
    }

    public static void storeGameId(String path, String name, int level){
        gamePath = path;
        gameName = name;
        gameLevel = level;
    }

    public static void storeGameDescriptionData(String game){
        VGDLFactory.GetInstance().init();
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
        ArrayList<String> typesPortalsList = new ArrayList<>();
        ArrayList<String> namesPortalsList = new ArrayList<>();
        ArrayList<String> typesResourcesList = new ArrayList<>();
        ArrayList<String> namesResourcesList = new ArrayList<>();

        ArrayList<String> interactionWithAvatar = new ArrayList<>();
        for(GameDescription.SpriteData sprite: gameDescription.getSpriteData()) {
            if (sprite.isAvatar) {
                avatarType = sprite.type;
                if (gameDescription.getInteractionData(avatarIndex, avatarIndex) != null) {
                    for (GameDescription.InteractionData interaction : gameDescription.getInteractionData(avatarIndex, avatarIndex)) {
                        interactionWithAvatar.add(interaction.type);
                    }
                }
            }
                else {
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
                        typesResourcesList.add(sprite.type);
                        namesResourcesList.add(sprite.name);
                    } else if (sprite.isPortal) {
                        typesPortalsList.add(sprite.type);
                        namesPortalsList.add(sprite.name);
                    } else if (sprite.isStatic) {
                        typesImmovableList.add(sprite.type);
                        namesImmovableList.add(sprite.name);
                    }else{
                        typesPassiveList.add(sprite.type);
                        namesPassiveList.add(sprite.name);
                    }
                }

        }
        typesNPC = listToString(typesNPCList, " ");
        namesNPC = listToString(namesNPCList, " ");
        typesImmovable = listToString(typesImmovableList, " ");
        namesImmovable = listToString(namesImmovableList, " ");
        typesPassive = listToString(typesPassiveList, " ");
        namesPassive = listToString(namesPassiveList, " ");
        typesPortals = listToString(typesPortalsList, " ");
        namesPortals = listToString(namesPortalsList, " ");
        typesResources = listToString(typesResourcesList, " ");
        namesResources = listToString(namesResourcesList, " ");

        interactionsWithAvatarTypes = listToString(interactionWithAvatar, " ");

        // Termination Data
        ArrayList<String> winTerminationType = new ArrayList<>();
        ArrayList<String> winTerminationLimit = new ArrayList<>();
        ArrayList<String> winTerminationSprites = new ArrayList<>();
        ArrayList<String> loseTerminationType = new ArrayList<>();
        ArrayList<String> loseTerminationLimit = new ArrayList<>();
        ArrayList<String> loseTerminationSprites = new ArrayList<>();
        for(GameDescription.TerminationData termination: gameDescription.getTerminationData()){
            System.out.println("Termination " + termination.win);
            if(termination.win != null){
                if(termination.win.equals("True")){
                    winTerminationType.add(termination.type);
                    winTerminationLimit.add(String.valueOf(termination.limit));
                    winTerminationSprites.add(StoreToCsv.listToString(termination.sprites, "-"));
                }else{
                    loseTerminationType.add(termination.type);
                    loseTerminationLimit.add(String.valueOf(termination.limit));
                    loseTerminationSprites.add(StoreToCsv.listToString(termination.sprites, "-"));
                }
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

    public static void storeResults(double[] results){
        victory=results[0];
        score=results[1];
        timeStep=results[2];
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

    public static List<String> getFromConfigDataString(String extractFrom, List<String> strings){
        List<String> values = new ArrayList<>();
        for(String s: strings){
            values.add(getFromStringAsDouble(extractFrom, s));
        }
        return values;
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
}
