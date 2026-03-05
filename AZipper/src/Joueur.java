
/**
 * Represents a player within a game
 * <p>
 * @author Yann Kong IN1 GI1
 * @version 21.0.8
 */
public class Joueur {

    /**
     * Class attribute representing the total of player instances
     */

    private static int nbPlayer = 0;

    /**
     * Name of the player
     */

    private final String name;

    /**
     * Score of the player, can't be negative
     */

    private int        score = 0;

    /**
     * Health of the player
     */
    private int health = 5;

    /**
     * Coordinate of the player length-wise
     */

    private int        xCoordinate = 0; // x coordinate within a level

    /**
     * Coordinate of the player width-wise
     */

    private int        yCoordinate = 0; // y coordiante within a level

    /**
     * Default Constructor Method
     */

    public Joueur(){
        this("Joueur" + (nbPlayer + 1));
    }

    /**
     * Constructor Method
     *
     * @param name a String value that represents the player's name
     */

    public Joueur(String name) {
        this.name = name;
        nbPlayer += 1; // On incrémente le nombre de joueurs par initialisation
    }
    //Methods associated to the coordinates of a player within a level

    /**
     * Constructor Method to set the coordinates of a player within a level
     *
     * @param x coordinate width-wise
     * @param y coordinate length-wise
     */
    public void setCoordinates(int x, int y){
        this.xCoordinate = x;
        this.yCoordinate = y;
    }
    // Methods associated to the score of a player


    /**
     * Method to add points to the player's score
     *
     * @param points positive int value to be added to the instance's score attribute
     */
    public void addScore(int points){
        if (points >=0){
            this.score += points;
        }
    }

    /**
     * Method to subtract points to the player's score
     *
     * @param points positive int value to be subtracted from the instance's score attribute
     */

    public void subtractScore(int points){
        if (points >= 0){
            this.score -= points;
        }
    }
    //Methods related to the player's health

    /**
     * Method to make the player take damage
     *
     * @param dmg int value, represents the amount of damage from a certain source (Traps, enemies)
     */
    public void takeDamage(int dmg){
        this.health -= dmg;
        if ( this.health <= 0) this.health = 0;
    }

    /**
     * Method to check the player's health, if he still has enough health to play
     *
     * @return boolean value, true if the player cannot continue to play, false if he still can
     */
    public boolean checkHealth(){
        if (this.health == 0) return true;
        return false;
    }

    /**
     * Method to increase the player's health points
     *
     * @param points
     */
    public void addHealth(int points){
        this.health += points;
    }

    // Setter Methods

    /**
     * Method that sets the score of a player to a specific value
     *
     * @param points int value that will be the instance's current score
     */

    public void setScore(int points){
        this.score = points;

        if (this.score < 0){
            this.score = 0;
        }
    }

    /**
     * Setter Method to set a certain value to the player's Health
     *
     * @param points int value, health will be set to this value
     */
    public void setHealth(int points){
        this.health = points;
        if (this.health < 0) this.health = 0;
    }

    // Getter Methods

    /**
     * getter method to return the total number of players created
     *
     * @return int value of the number of Player instance created
     */

    public static int getNbPlayer(){
        return nbPlayer;
    }

    /**
     * getter method to return the name of a player
     *
     * @return String value of the instance's name attribute
     */

    public String getName(){
        return this.name;
    }

    /**
     * getter method to return the score of a player
     *
     * @return int value of an instance's score attribute
     */

    public int getScore(){
        return this.score;
    }

    /**
     * getter method to return the player's x coordinate
     *
     * @return self-explanatory
     */
    public int getxCoordinate(){
        return this.xCoordinate;
    }

    /**
     * getter method to return the player's y coordiante
     *
     * @return self-explanatory
     */
    public int getyCoordinate(){
        return this.yCoordinate;
    }

    /**
     * getter method to return the player's health points
     *
     * @return self-explanatory
     */
    public int getHealth(){ return this.health;}

    //Override

    /**
     * Override of the equals method
     * verifies the equality between two players' name
     *
     * @param o Player instance
     * @return boolean value, true if player A is player B, false otherwise
     */

    @Override
    public boolean equals(Object o){
        if ( o instanceof Joueur ) {
            Joueur j = (Joueur) o;
            return (this.name).equalsIgnoreCase(j.getName());
        }
        else{
            return false;
        }
    }

    /**
     * Override of the toString method
     *
     * @return String value : {name} : {score} pt(s)
     */
    @Override
    public String toString(){
        String out = this.name + " : " + this.score;

        if ( this.score > 1 ){
            out += " pts";
        }
        else{
            out += " pt";
        }
        return out;
    }

}


