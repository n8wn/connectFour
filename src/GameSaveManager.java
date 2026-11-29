import java.util.ArrayList;

// Memento pattern: the CareTaker.
// Keeps every saved game and hands one back when asked.
// It only stores mementos and gives them back; it never reads or changes what is inside.
public class GameSaveManager {

    // Where all saved games are kept (save slot 0, 1, 2, ...)
    private final ArrayList<GameMemento> savedGames = new ArrayList<GameMemento>();

    // Adds a saved game to the list
    public void addMemento(GameMemento memento) {
        savedGames.add(memento);
    }

    // Gets the saved game requested from the list
    public GameMemento getMemento(int index) {
        return savedGames.get(index);
    }

    // How many saved games there are (used to build the Load menu)
    public int getSaveCount() {
        return savedGames.size();
    }
}
