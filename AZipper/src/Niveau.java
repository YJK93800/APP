/**
 * Represents a level in a game
 * <p>
 * @author Yann Kong IN1 GI1
 * @version 21.0.8
 */

import Exceptions.FileException;
import Exceptions.LevelException;
import Exceptions.PlayerException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Random;

public class Niveau {

    /**
     * Level Layout to be played
     */
    private Cell [][] level;

    /**
     * Original level
     */
    private Cell [][] originalLevel;
    /**
     * Player that will play the level
     */
    private Joueur player;

    /**
     * Total amount of coins within the level
     */
    private int totalCoins = 0;

    /**
     * x coordinate of the player's spawn point
     */
    private int xSpawn;

    /**
     * y coordinate of the player's spawn point
     */

    private int ySpawn;

    /** Constructor method to create a player
     *
     * @param level level design
     */
    public Niveau(String level, Joueur player){
        if (player == null) throw new PlayerException("Null player , cannot be initialized");
        if (level == null) throw new FileException("File does not exist");
        this.level = loadLevel(level);
        this.originalLevel = loadLevel(level);
        this.player = player;
        searchForTotalCoins();
    }

    /**
     * Method to laod the level to be played from a .txt file
     *
     * @param file String value, ending with .txt
     * @return char[][], the level that will be read, and played
     */

    private Cell[][] loadLevel(String file){
        Path currentDirectory = Paths.get("").toAbsolutePath();
        Path levelToLoad = currentDirectory.resolve("assets").resolve("LevelLayouts").resolve(file);
        Cell[][] level;
        char tmp;
        try {;
            List<String> lines = Files.readAllLines(levelToLoad);
            if (lines.isEmpty()) throw new FileException("File is Empty");

            int row = lines.size();
            int col = maxColSize(lines); //redundant since the levels are (and will be) a square matrix
            level = new Cell[row][col];

            for (int i = 0; i < row; i++) {
                String line = lines.get(i);
                if (line.length() < col){
                    line = String.format("%-" + col + "s",line);
                }
                for (int j = 0; j < col; j++){
                    level[i][j] = new Cell(i, j, Cell.charToType(line.charAt(j)));
                }
            }
        } catch (IOException e){
            System.err.println("Error, could not find level file from the given path: " + levelToLoad.toString());
            return null;
        }

        return level;

    }

    /**
     * Method to find the maximum col size of the file
     *
     * @param lines List<String> value, contains every lines of the level file
     * @return self-explanatory
     */
    private int maxColSize(List<String> lines){
        int max = lines.get(0).length();
        int row = lines.size();
        for (int i = 1 ; i < row ; i++){
            if (lines.get(i).length() > max) max = lines.get(i).length();
        }
        return max;
    }

    /**
     * Method to show the current player in the level
     *
     */
    public String showCurrentPlayer(){
        String position = "";
        if (this.player == null) System.out.println("Pas de joueurs");
        else {
            position = "x: " + this.player.getxCoordinate() + " y: " + this.player.getyCoordinate();
        }

        return position;
    }

    /**
     * Method to place the player in the first empty case found, in a set level
     *
     */
    public void placeaPlayer(){
        for (int i = 0; i < this.level.length; i++){
            for (int j = 0; j < this.level[i].length; j++){
                if (this.level[i][j].getType().equals("AIR")){
                    this.player.setCoordinates(i, j);
                    setXSpawn(i);
                    setYSpawn(j);
                    return;
                }
            }
        }
        throw new LevelException("No Valid Position Found");
    }

    /**
     * Method to randomly place a player in the level
     */
    public void placePlayer() {

        if (!hasAir()) throw new LevelException("Level contains only walls");

        Random rand = new Random();
        boolean searching = true;

        while (searching) {
            int i = rand.nextInt(this.level.length);
            int j = rand.nextInt(this.level[0].length);

            if (this.level[i][j].getType().equals("AIR")) {
                this.player.setCoordinates(i, j);
                setXSpawn(i);
                setYSpawn(j);
                searching = false;
            }
        }
    }

    /**
     * Private method to verify if the level contains an empty cell where the player can be
     *
     * @return true if the level has a cell Instance with the type attribute being "AIR"
     */
    private boolean hasAir(){
        for (int i = 0; i < level.length ; i++){
            for (int j = 0; j < level[0].length; j++){
                if (level[i][j].getType().equals("AIR")) return true;
            }
        }

        return false;
    }



    // Methods related to restarting the level
    /**
     * Creates a copy of the original, untouched level to restart a game
     *
     * @return char[][], the original level layout
     */
    private Cell[][] copyLevel(){
        Cell[][] copy = new Cell[this.originalLevel.length][this.originalLevel[0].length];
        for (int i = 0; i < this.originalLevel.length; i++){
            for (int j = 0; j < this.originalLevel[i].length; j++){
                Cell originalCell = this.originalLevel[i][j];
                copy[i][j] = new Cell(originalCell.getxPos(), originalCell.getyPos(), originalCell.getType());
            }
        }
        return copy;
    }

    /**
     * Restarts the entire level that was played
     */
    public void restart(){
        this.level = copyLevel();
        searchForTotalCoins();
    }

    // Coin-related methods

    /**
     * Method to search for the total amount of coins in a level
     *
     */
    private void searchForTotalCoins(){
        this.totalCoins = 0;
        for (int i = 0; i < this.level.length ; i++){
            for (int j = 0; j < this.level[i].length ; j++){
                if (this.level[i][j].getType() == "COINS") this.totalCoins += 1;
            }
        }
    }

    /**
     * Method to decrease the totalCoins attribute by 1, if a player picks up a coin
     *
     */
    public void decreaseTotalCoins(){
        this.totalCoins -= 1;
    }
    // Setter methods

    /**
     * Setter method to set the x coordinate of the player's spawn point
     *
     * @param x self-explanatory
     */
    public void setXSpawn(int x){
        this.xSpawn = x;
    }

    /**
     * Setter method to set the y coordinate of the player's spawn point
     *
     * @param y self-explanatory
     */
    public void setYSpawn(int y){
        this.ySpawn = y;
    }

    // Getter Methods
    /** Getter method to return the level's layout char[][]
     *
     * @return self-explanatory
     */
    public Cell[][] getLevelLayout(){
        return this.level;
    }

    /**
     * Getter method to return the current player in the level
     *
     * @return self-explainatory
     */
    public Joueur getPlayer(){
        return this.player;
    }

    /**
     * Getter method to return the total amount of coins in the level
     *
     * @return self-explanatory
     */
    public int getTotalCoins() {return this.totalCoins;}

    /**
     * Getter method to return the x coordinate of the player's spawn point
     *
     * @return self-explanator
     */
    public int getxSpawn(){ return this.xSpawn;}

    /**
     * Getter method to return the y coordinate of the player's spawn point
     *
     * @return self-explanatory
     */
    public int getySpawn(){ return this.ySpawn;}

    // Override

    /**
     * Override Method of toString, shows the level layout and the player's position within
     *
     * @return String value
     */
    @Override
    public String toString() {
        String display = "\n";
        for (int i = 0; i < this.level.length; i += 1) {
            for (int j = 0; j < this.level[i].length; j += 1) {
                if (this.player.getxCoordinate() == i && this.player.getyCoordinate() == j) display += "\uD83E\uDD11" + " ";
                else display += this.level[i][j].toString() + " ";
            }
            display += "\n";
        }

        display += showCurrentPlayer() + "\n";
        display += "Score : " + this.player.getScore() + "\n";
        display += "Pièces restantes: " + getTotalCoins() + "\n";
        display += "Points de vie: " + this.player.getHealth();
        return display;
    }
}


