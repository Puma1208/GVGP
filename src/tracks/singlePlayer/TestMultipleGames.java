package tracks.singlePlayer;

import tools.Utils;
import tracks.ArcadeMachine;
import tracks.StoreToCsv;

import java.util.Random;

public class TestMultipleGames {
    public static void main(String[] args){

        String spGamesCollections = "examples/all_games_sp.csv";
        String[][] games  = Utils.readGames(spGamesCollections);

        String MaastCTS = "MaastCTS2.Agent";

        boolean visuals = false;
        int seed = new Random().nextInt();
        int gameIdx = 74;
        int levelIdx = 2;
        String gameName = games[gameIdx][1];
        String game = games[gameIdx][0];
        String level1 = game.replace(gameName, gameName + "_lvl" + levelIdx);

        String recordActionsFile = null;
        System.out.println("Games[0] = " + games[gameIdx][0]);
        System.out.println("Games[1] = " + games[gameIdx][1]);
        StoreToCsv.storeGameId(game, gameName, levelIdx);
        StoreToCsv.storeGameDescriptionData(game);
        for(int i=0; i<5;i++){
            // Store level description
            double[] results = ArcadeMachine.runOneGame(game, level1, false, MaastCTS, recordActionsFile, seed, 0);
            StoreToCsv.storeResults(results);
            StoreToCsv.storeOneGameString();
        }

        StoreToCsv.closeCSV();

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
