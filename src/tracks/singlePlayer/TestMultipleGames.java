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
import core.vgdl.VGDLParser;
import tools.Utils;
import tracks.ArcadeMachine;

import java.util.Random;
import java.util.stream.IntStream;

public class TestMultipleGames {
    public static void main(String[] args){

        String spGamesCollections = "examples/all_games_sp.csv";
        String[][] games  = Utils.readGames(spGamesCollections);

        String MaastCTS = "MaastCTS2.Agent";

        boolean visuals = false;
        int seed = new Random().nextInt();
        int[] levels = IntStream.range(0, 4).toArray();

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
        }
    }

    public void storeData(Game game){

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
