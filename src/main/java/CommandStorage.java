import java.util.ArrayList;
import java.util.List;

public class CommandStorage {
	private final List<String> invalidCommands = new ArrayList<>();

	public void addInvalidCommand(String command) {
		invalidCommands.add(command);
	}

	public boolean invalidCommandPresent(String invalidCommand) {
		return invalidCommands.contains(invalidCommand);
	}
}
