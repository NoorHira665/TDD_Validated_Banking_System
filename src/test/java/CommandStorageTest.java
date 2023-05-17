import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CommandStorageTest {
	private final String INVALID_COMMAND = "blah";
	private final String INVALID_COMMAND_2 = "create";

	public CommandStorage commandStorage;

	@BeforeEach
	void setup() {
		commandStorage = new CommandStorage();
	}

	@Test
	public void can_add_invalid_command_to_storage() {
		commandStorage.addInvalidCommand(INVALID_COMMAND);
		assertTrue(commandStorage.invalidCommandPresent(INVALID_COMMAND));
	}

	@Test
	public void can_add_two_invalid_commands_to_storage() {
		commandStorage.addInvalidCommand(INVALID_COMMAND);
		commandStorage.addInvalidCommand(INVALID_COMMAND_2);
		assertTrue(commandStorage.invalidCommandPresent(INVALID_COMMAND));
		assertTrue(commandStorage.invalidCommandPresent(INVALID_COMMAND_2));
	}
}
