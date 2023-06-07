package banking;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MasterControlTest {
	private final String SAMPLE_VALID_CREATE_CHECKING_ACCOUNT_COMMAND = "create checking 12345678 1.0";
	private final String SAMPLE_VALID_CREATE_SAVINGS_ACCOUNT_COMMAND = "create savings 12345678 1.0";
	private final String SAMPLE_VALID_DEPOSIT_COMMAND = "deposit 12345678 100";

	MasterControl masterControl;
	private List<String> input;

	@BeforeEach
	void setUp() {
		input = new ArrayList<>();
		Bank bank = new Bank();
		masterControl = new MasterControl(new CommandValidator(bank), new CommandProcessor(bank),
				new CommandStorage(bank));
	}

	private void assertSingleCommand(String command, List<String> actual) {
		assertEquals(1, actual.size());
		assertEquals(command, actual.get(0));
	}

	@Test
	void extra_spaces_in_start_of_command_is_invalid() {
		input.add("  create savings 12345678 0.01");
		assertSingleCommand("  create savings 12345678 0.01", masterControl.start(input));
	}

	@Test
	void extra_spaces_in_middle_of_command_is_invalid() {
		input.add("create    checking 12345678 0.01");
		assertSingleCommand("create    checking 12345678 0.01", masterControl.start(input));
	}

	@Test
	void typo_in_create_command_is_invalid() {
		input.add("creat checking 12345678 1.0");
		List<String> actual = masterControl.start(input);
		assertSingleCommand("creat checking 12345678 1.0", actual);
	}

	@Test
	void typo_in_deposit_command_is_invalid() {
		input.add("deposiy 12345678 200");

		List<String> actual = masterControl.start(input);
		assertSingleCommand("deposiy 12345678 200", actual);
	}

	@Test
	void two_commands_with_typos_invalid() {
		input.add("creat checking 12345678 1.0");
		input.add("deposiy 12345678 100");

		List<String> actual = masterControl.start(input);
		assertEquals(2, actual.size());
		assertEquals("creat checking 12345678 1.0", actual.get(0));
		assertEquals("deposiy 12345678 100", actual.get(1));
	}

	@Test
	void creating_accounts_with_same_id_invalid() {
		input.add(SAMPLE_VALID_CREATE_CHECKING_ACCOUNT_COMMAND);
		input.add(SAMPLE_VALID_CREATE_CHECKING_ACCOUNT_COMMAND);

		List<String> actual = masterControl.start(input);
		assertEquals(2, actual.size());
		// assertEquals("Checking 12345678 0.00 1.00", actual.get(0));
		assertEquals(SAMPLE_VALID_CREATE_CHECKING_ACCOUNT_COMMAND, actual.get(1));

	}

	@Test
	void cannot_open_checking_account_with_typo() {
		input.add("create chiking 12345678 0.01");
		assertSingleCommand("create chiking 12345678 0.01", masterControl.start(input));
	}

	@Test
	void cannot_open_savings_account_with_typo() {
		input.add("create savingss 12345678 0.01");
		assertSingleCommand("create savingss 12345678 0.01", masterControl.start(input));
	}

	@Test
	void cannot_open_cd_account_without_balance() {
		input.add("create cd 12345678 0.01");
		assertSingleCommand("create cd 12345678 0.01", masterControl.start(input));
	}

	@Test
	void cannot_deposit_into_account_that_does_not_exist() {
		input.add(SAMPLE_VALID_DEPOSIT_COMMAND);

		assertSingleCommand(SAMPLE_VALID_DEPOSIT_COMMAND, masterControl.start(input));
	}

	@Test
	void cannot_deposit_into_cd_account() {
		input.add("create cd 12345678 1 1000");
		input.add(SAMPLE_VALID_DEPOSIT_COMMAND);

		List<String> actual = masterControl.start(input);
		assertEquals(2, actual.size());
		assertEquals(SAMPLE_VALID_DEPOSIT_COMMAND, actual.get(1));
	}

	@Test
	void cannot_deposit_more_than_a_thousand_into_checking_accounts() {
		input.add(SAMPLE_VALID_CREATE_CHECKING_ACCOUNT_COMMAND);
		input.add("deposit 12345678 1001");

		List<String> actual = masterControl.start(input);
		assertEquals(2, actual.size());
		assertEquals("deposit 12345678 1001", actual.get(1));
	}

	@Test
	void cannot_deposit_more_than_twenty_five_hundred_dollars_into_savings() {
		input.add(SAMPLE_VALID_CREATE_SAVINGS_ACCOUNT_COMMAND);
		input.add("deposit 12345678 2501");

		List<String> actual = masterControl.start(input);
		assertEquals(2, actual.size());
		assertEquals("deposit 12345678 2501", actual.get(1));
	}

	@Test
	void cannot_create_an_account_that_is_not_an_eight_digit_number() {
		input.add("create checking 123456 0.01");
		assertSingleCommand("create checking 123456 0.01", masterControl.start(input));
	}

	@Test
	void sample_make_sure_this_passes_unchanged_or_you_will_fail() {
		input.add("Create savings 12345678 0.6");
		input.add("Deposit 12345678 700");
		input.add("Deposit 12345678 5000");
		input.add("creAte cHecKing 98765432 0.01");
		input.add("Deposit 98765432 300");
		input.add("Transfer 98765432 12345678 300");
		input.add("Pass 1");
		input.add("Create cd 23456789 1.2 2000");
		List<String> actual = masterControl.start(input);

		assertEquals(5, actual.size());
		assertEquals("Savings 12345678 1000.50 0.60", actual.get(0));
		assertEquals("Deposit 12345678 700", actual.get(1));
		assertEquals("Transfer 98765432 12345678 300", actual.get(2));
		assertEquals("Cd 23456789 2000.00 1.20", actual.get(3));
		assertEquals("Deposit 12345678 5000", actual.get(4));
	}

}