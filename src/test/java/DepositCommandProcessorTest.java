import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class DepositCommandProcessorTest {
	private final double DEPOSIT_AMOUNT_TEST = 100;
	private final double CD_ACCOUNT_STARTING_BALANCE = 500;
	private final String ID_TEST = "12345678";
	private final String ID_TEST_2 = "87654321";
	private final Double APR_TEST = 1.0;
	private final String ACCOUNT_TYPE_TEST = "checking account";

	private CommandProcessor commandProcessor;
	private Bank bank;

	@BeforeEach
	void setup() {
		bank = new Bank();
		commandProcessor = new CommandProcessor(bank);
	}

	@Test
	void empty_account_has_balance_equal_to_deposit_amount() {
		String inputString = "create checking 12345678 1.0";
		String inputString3 = "deposit 12345678 100";
		commandProcessor.execute(inputString);
		commandProcessor.execute(inputString3);
		assertEquals(DEPOSIT_AMOUNT_TEST, bank.getAccountById(ID_TEST).getBalance());
	}

	@Test
	void non_empty_account_has_balance_equal_to_deposit_amount_plus_original_balance() {
		String inputString2 = "create cd 87654321 1.0 500";
		String inputString4 = "deposit 87654321 100";
		commandProcessor.execute(inputString2);
		commandProcessor.execute(inputString4);
		assertEquals(CD_ACCOUNT_STARTING_BALANCE + DEPOSIT_AMOUNT_TEST, bank.getAccountById(ID_TEST_2).getBalance());
	}
}
