package banking;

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
	void invalid_commands_storage_is_empty_at_start() {
		assertEquals(0, commandStorage.returnInvalidCommands().size());
	}

	@Test
	public void invalid_command_is_stored() {
		commandStorage.addInvalidCommand(INVALID_COMMAND);
		TestInvalidCommandsList.add(INVALID_COMMAND);
		assertEquals(INVALID_COMMAND, commandStorage.returnInvalidCommands().get(0));

	}

	@Test
	public void can_add_two_invalid_commands_to_storage() {
		commandStorage.addInvalidCommand(INVALID_COMMAND);
		commandStorage.addInvalidCommand(INVALID_COMMAND_2);
		TestInvalidCommandsList.add(INVALID_COMMAND);
		TestInvalidCommandsList.add(INVALID_COMMAND_2);
		assertEquals(INVALID_COMMAND, commandStorage.returnInvalidCommands().get(0));
		assertEquals(INVALID_COMMAND_2, commandStorage.returnInvalidCommands().get(1));
	}

	@Test
	void only_one_invalid_command_is_currently_stored() {
		commandStorage.addInvalidCommand(INVALID_COMMAND);
		assertEquals(1, commandStorage.returnInvalidCommands().size());
	}

	@Test
	void two_invalid_commands_currently_stored() {
		commandStorage.addInvalidCommand(INVALID_COMMAND);
		commandStorage.addInvalidCommand(INVALID_COMMAND_2);
		assertEquals(2, commandStorage.returnInvalidCommands().size());
	}
}
