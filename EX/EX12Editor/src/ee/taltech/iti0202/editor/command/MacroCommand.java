package ee.taltech.iti0202.editor.command;

/**
 * Macro command - executes multiple commands as a single unit.
 * Implements the Composite pattern for commands.
 */
public class MacroCommand implements Command {

    /**
     * Constructor for MacroCommand.
     */
    public MacroCommand() {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Adds a command to this macro.
     *
     * @param command the command to add
     */
    public void addCommand(Command command) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public void execute() {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public void undo() {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public boolean canExecute() {
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
