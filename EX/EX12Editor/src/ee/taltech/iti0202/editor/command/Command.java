package ee.taltech.iti0202.editor.command;

/**
 * Command interface for the Command pattern.
 * All commands must be executable and undoable.
 */
public interface Command {
    /**
     * Executes the command.
     */
    void execute();

    /**
     * Undoes the command, reverting its effects.
     */
    void undo();

    /**
     * Checks if this command can be executed in the current document state.
     *
     * @return true if the command can be executed, false otherwise
     */
    boolean canExecute();
}
