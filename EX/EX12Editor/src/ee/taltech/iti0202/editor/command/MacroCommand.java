package ee.taltech.iti0202.editor.command;

import java.util.ArrayList;
import java.util.List;

/**
 * Macro command - executes multiple commands as a single unit.
 * Implements the Composite pattern for commands.
 */
public class MacroCommand implements Command {
    List<Command> commands = new ArrayList<>();
    boolean executed = false;

    /**
     * Constructor for MacroCommand.
     */
    public MacroCommand() {
    }

    /**
     * Adds a command to this macro.
     *
     * @param command the command to add
     */
    public void addCommand(Command command) {
        commands.add(command);
    }

    @Override
    public void execute() {
        if (!canExecute()) {
            throw new IllegalStateException();
        }

        commands.forEach(Command::execute);

        executed = true;
    }

    @Override
    public void undo() {
        if (!canExecute() || !executed) {
            throw new IllegalStateException();
        }

        commands.reversed().forEach(Command::undo);
    }

    @Override
    public boolean canExecute() {
        return !commands.isEmpty() && commands.stream().allMatch(Command::canExecute);
    }
}
