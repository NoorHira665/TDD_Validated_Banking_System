package banking;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CommandStorageTest {
	private final String TEST_ACCOUNT_OUTPUT_STATE = "Savings 12345678 1000.50 2.00";
	private final String TEST_ACCOUNT_OUTPUT_STATE_2 = "Checking 87654321 845.50 2.00";
	private final double APR = 2.0;
	private final String TEST_ID = "12345678";
	private final String TEST_ID_2 = "87654321";
	private final String VALID_COMMAND = "create checking 12345678";
	private final String VALID_COMMAND_2 = "Deposit 12345678 700";
	private final String VALID_COMMAND_3 = "Transfer 87654321 12345678 300";
	private final String VALID_COMMAND_4 = "trAnsFer 12345678 87654321 300";
	private final String VALID_COMMAND_5 = "Deposit 87654321 700";
	private final String INVALID_COMMAND = "blah";
	private final String INVALID_COMMAND_2 = "create";
	public CommandStorage commandStorage;
	List<String> TestInvalidCommandsList = new ArrayList<>();
	List<String> TestValidCommandList = new ArrayList<>();
	Bank bank;

	@BeforeEach
	void setup() {
		bank = new Bank();
		commandStorage = new CommandStorage(bank);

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
		System.out.println(commandStorage.getOutput());
	}

	@Test
	void only_one_invalid_command_is_currently_stored() {
		commandStorage.addInvalidCommand(INVALID_COMMAND);
		assertEquals(1, commandStorage.returnInvalidCommands().size());
		System.out.println(commandStorage.getOutput());
	}

	@Test
	void two_invalid_commands_currently_stored() {
		commandStorage.addInvalidCommand(INVALID_COMMAND);
		commandStorage.addInvalidCommand(INVALID_COMMAND_2);
		assertEquals(2, commandStorage.returnInvalidCommands().size());
	}

	@Test
	void transaction_history_is_empty_at_start() {
		assertEquals(0, commandStorage.getValidCommands().size());
		System.out.println(commandStorage.getOutput());
	}

	@Test
	void valid_command_is_stored_for_an_id() {
		bank.openSavingsAccount(TEST_ID, APR);
		commandStorage.addValidCommand(VALID_COMMAND_2);
		assertEquals(VALID_COMMAND_2, commandStorage.getValidCommands().get(TEST_ID).get(0));
		System.out.println(commandStorage.getOutput());
	}

	@Test
	void two_valid_commands_are_stored_for_an_id() {
		bank.openSavingsAccount(TEST_ID, APR);
		commandStorage.addValidCommand(VALID_COMMAND_2);
		commandStorage.addValidCommand(VALID_COMMAND_2);
		assertEquals(VALID_COMMAND_2, commandStorage.getValidCommands().get(TEST_ID).get(0));
		assertEquals(VALID_COMMAND_2, commandStorage.getValidCommands().get(TEST_ID).get(1));
		System.out.println(commandStorage.getOutput());
	}

	@Test
	void store_valid_commands_for_two_ids_transaction_history() {
		bank.openSavingsAccount(TEST_ID, APR);
		bank.openCheckingAccount(TEST_ID_2, APR);
		commandStorage.addValidCommand(VALID_COMMAND_2);
		commandStorage.addValidCommand("DEpOsIt 87654321 200");
		assertEquals(VALID_COMMAND_2, commandStorage.getValidCommands().get(TEST_ID).get(0));
		assertEquals("DEpOsIt 87654321 200", commandStorage.getValidCommands().get(TEST_ID_2).get(0));
		System.out.println(commandStorage.getOutput());
	}

	@Test
	void output_is_empty_initially() {
		assertEquals(0, commandStorage.getOutput().size());
		System.out.println(commandStorage.getOutput());
	}

	@Test
	void correct_account_state_is_output() {
		bank.openSavingsAccount(TEST_ID, APR);
		bank.addMoneyThroughBank(TEST_ID, 1000.5023);
		assertEquals(TEST_ACCOUNT_OUTPUT_STATE, commandStorage.getOutput().get(0));
		System.out.println(commandStorage.getOutput());
	}

	@Test
	void can_output_two_account_states() {
		bank.openSavingsAccount(TEST_ID, APR);
		bank.openCheckingAccount(TEST_ID_2, APR);
		bank.addMoneyThroughBank(TEST_ID, 1000.50234);
		bank.addMoneyThroughBank(TEST_ID_2, 845.5);
		assertEquals(TEST_ACCOUNT_OUTPUT_STATE, commandStorage.getOutput().get(0));
		assertEquals(TEST_ACCOUNT_OUTPUT_STATE_2, commandStorage.getOutput().get(1));
		System.out.println(commandStorage.getOutput());
	}

	@Test
	void output_account_state_with_one_transaction_history() {
		bank.openSavingsAccount(TEST_ID, APR);
		bank.addMoneyThroughBank(TEST_ID, 1000.50234);
		commandStorage.addValidCommand(VALID_COMMAND_2);
		assertEquals(TEST_ACCOUNT_OUTPUT_STATE, commandStorage.getOutput().get(0));
		assertEquals(VALID_COMMAND_2, commandStorage.getOutput().get(1));
		System.out.println(commandStorage.getOutput());
	}

	@Test
	void output_account_state_with_two_transaction_histories() {
		bank.openSavingsAccount(TEST_ID, APR);
		bank.openCheckingAccount(TEST_ID_2, APR);
		bank.addMoneyThroughBank("12345678", 1000.50234);

		commandStorage.addValidCommand(VALID_COMMAND);
		commandStorage.addValidCommand(VALID_COMMAND_4);
		commandStorage.addValidCommand(VALID_COMMAND_2);
		assertEquals(TEST_ACCOUNT_OUTPUT_STATE, commandStorage.getOutput().get(0));
		assertEquals(VALID_COMMAND_4, commandStorage.getOutput().get(1));
		System.out.println(commandStorage.getOutput());
	}

	@Test
	void output_two_account_states_with_transaction_histories() {
		bank.openSavingsAccount(TEST_ID, APR);
		bank.openCheckingAccount(TEST_ID_2, APR);
		bank.addMoneyThroughBank(TEST_ID, 1000.50234);
		commandStorage.addValidCommand(VALID_COMMAND_2);
		bank.addMoneyThroughBank(TEST_ID_2, 845.50423);
		commandStorage.addValidCommand(VALID_COMMAND_5);
		assertEquals(TEST_ACCOUNT_OUTPUT_STATE, commandStorage.getOutput().get(0));
		assertEquals(VALID_COMMAND_2, commandStorage.getOutput().get(1));
		assertEquals(TEST_ACCOUNT_OUTPUT_STATE_2, commandStorage.getOutput().get(2));
		assertEquals(VALID_COMMAND_5, commandStorage.getOutput().get(3));
		System.out.println(commandStorage.getOutput());
	}

	@Test
	void output_account_state_transaction_history_and_invalid_commands() {
		bank.openSavingsAccount(TEST_ID, APR);
		bank.addMoneyThroughBank("12345678", 1000.50234);
		commandStorage.addInvalidCommand(INVALID_COMMAND);
		commandStorage.addValidCommand(VALID_COMMAND_2);
		assertEquals(TEST_ACCOUNT_OUTPUT_STATE, commandStorage.getOutput().get(0));
		assertEquals(VALID_COMMAND_2, commandStorage.getOutput().get(1));
		assertEquals(INVALID_COMMAND, commandStorage.getOutput().get(2));
		System.out.println(commandStorage.getOutput());

	}

}
