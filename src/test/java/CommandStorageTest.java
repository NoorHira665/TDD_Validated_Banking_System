import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CommandStorageTest {
	private final String INVALID_COMMAND = "blah";
	private final String INVALID_COMMAND_2 = "create";
	public CommandStorage commandStorage;
	List<String> TestInvalidCommandsList = new ArrayList<>();

	@BeforeEach
	void setup() {
		commandStorage = new CommandStorage();
	}

	@Test
	public void invalid_command_is_stored() {
		commandStorage.addInvalidCommand(INVALID_COMMAND);
		TestInvalidCommandsList.add(INVALID_COMMAND);
		assertEquals(TestInvalidCommandsList, commandStorage.returnInvalidCommands());
	}

	@Test
	public void can_add_two_invalid_commands_to_storage() {
		commandStorage.addInvalidCommand(INVALID_COMMAND);
		commandStorage.addInvalidCommand(INVALID_COMMAND_2);
		TestInvalidCommandsList.add(INVALID_COMMAND);
		TestInvalidCommandsList.add(INVALID_COMMAND_2);
		assertEquals(TestInvalidCommandsList, commandStorage.returnInvalidCommands());
	}
}
