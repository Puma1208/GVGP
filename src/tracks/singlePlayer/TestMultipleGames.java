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

//
        String recordActionsFile = null;
//        System.out.println("Games[0] = " + games[gameIdx][0]);
//        System.out.println("Games[1] = " + games[gameIdx][1]);

        for(int gameIdx=103; gameIdx<122;gameIdx++){
            long oneGameStart = System.nanoTime();
            long total = 0;
            String gameName = games[gameIdx][1];
            String game = games[gameIdx][0];
            StoreToCsv.storeGameDescriptionData(game);
            for(int levelIdx=0; levelIdx<5;levelIdx++){
                StoreToCsv.storeGameId(game, gameName, levelIdx);
                String level1 = game.replace(gameName, gameName + "_lvl" + levelIdx);
                System.out.println("Playing game " + gameName + " level " + level1);
                for(int i=0; i<5;i++){
                    // Store level description
                    long startGame = System.nanoTime();
                    int seed = new Random().nextInt();
                    double[] results = ArcadeMachine.runOneGame(game, level1, false, MaastCTS, recordActionsFile, seed, 0);
                    StoreToCsv.storeResults(results);
                    StoreToCsv.storeOneGameString();
                    StoreToCsv.resetStateObservation = false;
                    long endTime = System.nanoTime();
                    total += (endTime-startGame);
                    double seconds = (double)(endTime-startGame)/1_000_000_000.0;
                    System.out.println("The game lasts "+ seconds);
                }
                StoreToCsv.resetStateObservation = true;
            }
            long oneGameEnd = System.nanoTime();
            double oneGameSeconds = (double)(oneGameEnd-oneGameStart)/1_000_000_000.0;
            System.out.println("The game with all levels take " + (oneGameSeconds) + " so total " + ((double)(total)/1_000_000_000.0));
            StoreToCsv.closeCSV();
            StoreToCsv.setCsvWriterNull();

        }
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
