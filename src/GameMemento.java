// Memento pattern: the Memento.
// Stores a copy of the game at the moment it was saved.
public class GameMemento {

    // The game state stored in the memento object
    private final Cell[][] grid;          // where every piece is
    private final boolean playerOneTurn;  // whose turn it is
    private final Cell winner;            // who won (null if nobody yet)
    private final boolean draw;           // is it a draw

    // Save a new game state to the memento object
    public GameMemento(Cell[][] gridSave, boolean playerOneTurn, Cell winner, boolean draw) {
        // copy the board row by row, so later moves cannot change this save
        this.grid = new Cell[gridSave.length][];
        for (int row = 0; row < gridSave.length; row++) {
            this.grid[row] = gridSave[row].clone();
        }
        this.playerOneTurn = playerOneTurn;
        this.winner = winner;
        this.draw = draw;
    }

    // Return the values stored in the memento
    public Cell[][] getSavedGrid()     { return grid; }
    public boolean isPlayerOneTurn()   { return playerOneTurn; }
    public Cell getSavedWinner()       { return winner; }
    public boolean isSavedDraw()       { return draw; }
}
