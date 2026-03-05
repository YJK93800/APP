/**
 * Represents a level in a game
 * <p>
 * @author Yann Kong IN1 GI1
 * @version 21.0.8
 */


import java.util.Scanner;

public class Main {

    public static void main(String[] args)
        throws java.io.IOException{
        initialization(args);
   }


    /**
     * Method to play multiple levels consecutively
     *
     * @param args String[] value, contains every level to be played
     */
   public static void initialization(String[] args){
        if (args.length == 0) {
            System.err.println("No files were input");
            return;
        }
        Scanner sc = new Scanner(System.in);
        Joueur player = null;
        boolean playing = true;
        int levelIndex = 0;

        System.out.println("Veuillez entrer un pseudonyme : ");
        if (sc.hasNext()){
            String name = sc.next();
            player = new Joueur(name);
        }
       //============================================================
        while (levelIndex < args.length && playing){
            Game game = new Game(player, args[levelIndex]);
            boolean outcome = play(game);

            if (outcome) levelIndex += 1;
            else {
                System.out.println("Voulez-vous recommencer depuis le premier niveau ? (Y/N)");
                String line = sc.next();
                char key = line.charAt(0);

                if (key == 'N'){
                    playing = false;
                }
                else {
                    restartAllLevels(player, args);
                    levelIndex = 0;
                }
            }
        }



   }

    /**
     * Method to start playing a specified level
     *
     * @param game Game instance, to be played
     * @return boolean value, true if the game is won, false if lost
     */
    public static boolean play(Game game){

        Scanner sc = new Scanner(System.in);
        char key = ' ';
        boolean playing = true;

        while(playing){

            boolean inGame = true;
            System.out.println(game.getNiv().toString());

            while(inGame){
                if (loseGame(game)) break;
                if (winGame(game)) return true;

                if (sc.hasNext()){
                    String line = sc.next();
                    if (line.length() == 1) key = line.charAt(0);
                }

                if (key == 'p') break;
                game.movement(key);
            }
            //============================
            System.out.println("Voulez-vous continuer le niveau actuel depuis zéro (pas fun) ? (Y/N)");
            String line = sc.next();
            key = line.charAt(0);

            if (key == 'N'){
                playing = false;
            }
            else {
                game.restart();
            }
        }
        return false;
    }

    /**
     * Method to verify if the player won by picking up every coins scattered in the level
     *
     * @param game Game instance, current game being played
     * @return
     */
    public static boolean winGame(Game game){
        if (game.getNiv().getTotalCoins() == 0){
            System.out.println("NIVEAU TERMINÉ");
            return true;
        }
        return false;
    }

    /**
     * Method to verify if the player lost by losing all his health points
     *
     * @param game Game instance, current game being played
     * @return
     */
    public static boolean loseGame(Game game){
        if (game.getNiv().getPlayer().getHealth() == 0){
            System.out.println("GAME OVER");
            return true;
        }
        return false;
    }

    /**
     * Method to restart every levels
     *
     * @param player
     * @param args
     */
    public static void restartAllLevels(Joueur player, String[] args){
        for (int i = 0; i < args.length ; i++){
            Game game = new Game(player, args[i]);
            game.restart();
        }
    }
}