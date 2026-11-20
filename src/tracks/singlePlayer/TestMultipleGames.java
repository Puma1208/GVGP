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

        String recordActionsFile = null;

        int FIRST_GAME = 103;
        int LAST_GAME = 122;
        int INDEX_LEVEL = 5;
        int RUNS = 5;

        for(int gameIdx=FIRST_GAME; gameIdx<LAST_GAME;gameIdx++){
            long oneGameStart = System.nanoTime();
            long total = 0;
            String gameName = games[gameIdx][1];
            String game = games[gameIdx][0];
            StoreToCsv.storeGameDescriptionData(game);
            for(int levelIdx=0; levelIdx<INDEX_LEVEL;levelIdx++){
                StoreToCsv.storeGameId(game, gameName, levelIdx);
                String level1 = game.replace(gameName, gameName + "_lvl" + levelIdx);
                System.out.println("Playing game " + gameName + " level " + level1);
                for(int i=0; i<RUNS;i++){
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

}
