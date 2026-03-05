/**
 * Represents a level in a game
 * <p>
 * @author Yann Kong IN1 GI1
 * @version 21.0.8
 */


import Exceptions.CellException;


public class Cell {

    private int xPos;
    private int yPos;
    private String type;


    /**
     * Constructor Method to create a cell
     *
     * @param xPos x position of the cell in the level
     * @param yPos y position of the cell in the level
     * @param type the type of the character shown in the level file
     */
    public Cell(int xPos, int yPos, String type){
        this.xPos = xPos;
        this.yPos = yPos;
        this.type = type;
    }

    /**
     * Method to convert a character in a level, into its cell type
     *
     * @param c char value, character representing the wall
     * @return String value, cell type
     */
    public static String charToType(char c){
        String type;
        switch(c){
            case '#':
                type = "WALL";
                break;
            case ' ':
                type = "AIR";
                break;
            case '.':
                type = "COINS";
                break;
            case '*':
                type = "TRAP";
                break;
            case 'D':
                type = "DOOR";
                break;
            default :
                throw new CellException("Unknown Cell type");
        }
        return type;
    }
    //Setter Methods

    /**
     * Method to modify the type of the cell
     *
     * @param type String value, WALL AIR COIN TRAP
     */

    public void setType(String type){
        this.type = type;
    }

    //Getter methods

    /**
     * Getter Method to return the x position of the cell
     *
     * @return
     */

    public int getxPos(){ return this.xPos; }

    /**
     * Getter method to return the y position of the cell
     *
     * @return
     */

    public int getyPos(){ return this.yPos; }

    /**
     * Getter method to return the type of the cell
     *
     * @return String value, can be WALL, COIN, TRAP, AIR
     */

    public String getType(){ return this.type; }

    //Override Methods
    @Override
    public String toString(){
        String display = null;

        switch(this.type){
            case "WALL":
                display = "#";
                break;
            case "AIR":
                display = " ";
                break;
            case "TRAP":
                display = "*";
                break;
            case "COINS":
                display = ".";
                break;
            case "DOOR":
                display = "D";
                break;
        }

        if (display == null){
            throw new CellException("Cell does not possess a type");
        }
        return display;
    }
}
