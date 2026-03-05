/**
 * Class to start a game
 * <p>
 * @author Yann Kong IN1 GI1
 * @version 21.0.8
 */

public class Game {

    /**
     * Game that will be initialized
     */
    private Niveau niv;

    /**
     * Constructor method to boot up a game
     *
     * @param player to be placed in the level
     * @param level the level to be played with
     */
    public Game(Joueur player, String level){
        this.niv = new Niveau(level, player);
        this.niv.placePlayer();
    }

    /**
     * private method checking if a position is valid to be moved in
     *
     * @param i traversal width wise
     * @param j traversal length wise
     * @return boolean, true if position is valid, false otherwise
     */
    private boolean checkPosition(int i, int j){
        Cell[][] level = this.niv.getLevelLayout();

        if ( i < 0 || i >= level.length) return false;
        else if (j < 0 || j >= level[0].length) return false;

        if (level[i][j].getBlocking()){
            return cellProperty(level[i][j]);
        }
        return false;
    }


    /**
     * Enum type, represents the player's available move state
     */
    public enum move{
        UP, DOWN, LEFT, RIGHT, STANDING;
    }

    /**
     * Method to move one tile
     *
     * @param x int value, represents the x coordinate of the tile to move to
     * @param y int value, represents the y coordinate of the tile to move to
     */

    public void moveOneTile(int x, int y){
        Cell[][] level = this.niv.getLevelLayout();

        if (torusMove(x,y)) {
            System.out.println("\033[2J\033[1;1H");
            System.out.println(this.niv.toString());
            return;
        }
        else if (checkPosition(x , y)){
            level[this.niv.getPlayer().getxCoordinate()][this.niv.getPlayer().getyCoordinate()].setType("AIR");
            this.niv.getPlayer().setCoordinates(x, y);
        }
        System.out.println("\033[2J\033[1;1H");
        System.out.println(this.niv.toString());
    }

    /**
     * Method to leave the side of level and come out from the opposite side
     *
     * @param x int value, coordinate
     * @param y int value, coordinate
     * @return boolean, true if we can do that move, false otherwise
     */
    public boolean torusMove(int x, int y){
        Cell[][] level = this.niv.getLevelLayout();
        if ( x < 0 ){
            if (level[level.length - 1][y].getType().equals("AIR")){
                this.niv.getPlayer().setCoordinates(level.length - 1, y);
                return true;
            }
        }
        else if ( x >= level.length ){
            if (level[0][y].getType().equals("AIR")){
                this.niv.getPlayer().setCoordinates(0, y);
                return true;
            }
        }

        else if ( y < 0 ){
            if (level[x][level[0].length - 1].getType().equals("AIR")){
                this.niv.getPlayer().setCoordinates(x, level[0].length - 1);
                return true;
            }
        }
        else if ( y >= level[0].length ){
            if (level[x][0].getType().equals("AIR")){
                this.niv.getPlayer().setCoordinates(x, 0);
                return true;
            }
        }

        return false;
    }

    /**
     * Method to make the player move within the level
     *
     * @param key String value, Z Q S D to move UP LEFT DOWN RIGHT
     */
    public void movement(char key){
        move moving = move.STANDING;
        //Player's Coordinates
        int x = this.niv.getPlayer().getxCoordinate();
        int y = this.niv.getPlayer().getyCoordinate();
        //moving
        if (key == 'z') moving = move.UP;
        else if (key == 's') moving = move.DOWN;
        else if (key == 'q') moving = move.LEFT;
        else if (key == 'd') moving = move.RIGHT;

        switch (moving){
            case UP:
                moveOneTile(x-1, y);
                return;
            case DOWN:
                moveOneTile(x+1, y);
                return;
            case LEFT:
                moveOneTile(x, y-1);
                return;
            case RIGHT:
                moveOneTile(x, y+1);
                return;
            case STANDING:
                System.out.println(this.niv.toString());
                backToSpawn();
                return;
        }


    }

    /**
     * Method to send the player back to his spawn point
     */
    public void backToSpawn(){
        moveOneTile(this.niv.getxSpawn(), this.niv.getySpawn());
    }

    public void restart(){
        this.niv.getPlayer().setHealth(5);
        this.niv.getPlayer().setScore(0);
        this.niv.restart();
        backToSpawn();
    }

    // Cell methods

    public boolean cellProperty(Cell tile){

        if (tile.getType().equals("COINS")){
            this.niv.getPlayer().addScore(10);
            this.niv.decreaseTotalCoins();
            return true;
        }
        else if (tile.getType().equals("TRAP")){
            this.niv.getPlayer().takeDamage(2);
            tile.setType("AIR");
            backToSpawn();
            return false;
        }
        return true;
    }


    // Getter methods

    /**s
     * Getter method of the attribute niv which represents the level to be played
     *
     * @return self-explanatory
     */
    public Niveau getNiv(){
        return this.niv;
    }

}
