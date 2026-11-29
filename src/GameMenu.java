import javax.swing.*;

// The "Game" menu: Save Game and Load Game buttons for the Memento pattern.
// It is also an Observer, so its text follows the current theme like the rest of the window.
public class GameMenu extends JMenu implements Observer {

    private final ThemeManager themeManager;   // the Subject (Observer pattern)
    private final BoardPanel boardPanel;       // does the actual save / load
    private final GameSaveManager saveManager; // the CareTaker, read only to list the saves
    private final JMenu loadMenu;

    public GameMenu(ThemeManager themeManager, BoardPanel boardPanel, GameSaveManager saveManager) {
        super("Game");
        this.themeManager = themeManager;
        this.boardPanel = boardPanel;
        this.saveManager = saveManager;

        // Save Game: store the current game as a new save slot
        JMenuItem saveItem = new JMenuItem("Save Game");
        saveItem.addActionListener(e -> {
            if (boardPanel.saveGame()) {
                rebuildLoadMenu();
            } else {
                JOptionPane.showMessageDialog(boardPanel, "The game is over, there is nothing to save.");
            }
        });

        // Load Game: one item per saved game
        loadMenu = new JMenu("Load Game");
        rebuildLoadMenu();

        add(saveItem);
        add(loadMenu);

        this.themeManager.attach(this);   // subscribe to theme changes
        update();                         // apply the current theme
    }

    // Lists every save in the CareTaker as "Save 1", "Save 2", ...
    private void rebuildLoadMenu() {
        loadMenu.removeAll();
        if (saveManager.getSaveCount() == 0) {
            JMenuItem empty = new JMenuItem("No saved games");
            empty.setEnabled(false);
            loadMenu.add(empty);
            return;
        }
        for (int i = 0; i < saveManager.getSaveCount(); i++) {
            int index = i;
            JMenuItem item = new JMenuItem("Save " + (i + 1));
            item.addActionListener(e -> {
                if (!boardPanel.loadGame(index)) {
                    JOptionPane.showMessageDialog(boardPanel, "Wait for the AI to finish its move, then load.");
                }
            });
            loadMenu.add(item);
        }
    }

    // Called by ThemeManager whenever the theme changes
    @Override
    public void update() {
        setForeground(themeManager.getState().getText());
    }
}
