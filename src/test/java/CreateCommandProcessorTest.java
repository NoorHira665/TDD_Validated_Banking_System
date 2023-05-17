import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CreateCommandProcessorTest {
	private static final double STARTING_BALANCE_TEST = 500;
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
		String inputString = "create checking 12345678 1.0";
		String inputString2 = "create cd 87654321 1.0 500";
		commandProcessor.execute(inputString);
		commandProcessor.execute(inputString2);
	}

	@Test
	void created_account_has_supplied_APR() {
		Double actualAPR = APR_TEST;
		assertEquals(actualAPR, bank.getAccounts().get(ID_TEST).getApr());
	}

	@Test
	void created_account_has_supplied_ID() {
		String actualID = ID_TEST;
		assertEquals(actualID, bank.getAccountID(bank.getAccounts().get(ID_TEST)));
	}

	@Test
	void created_account_has_correct_account_type() {
		String actualAccountType = ACCOUNT_TYPE_TEST;
		assertEquals(actualAccountType, bank.getAccounts().get(ID_TEST).getAccountType());
	}

	@Test
	void created_cd_account_has_correct_balance() {
		Double actualBalance = STARTING_BALANCE_TEST;
		assertEquals(actualBalance, bank.getAccounts().get(ID_TEST_2).getBalance());
	}

	@Test
	void bank_contains_created_accounts() {
		assertTrue(bank.accountExistsByQuickID(ID_TEST));
		assertTrue(bank.accountExistsByQuickID(ID_TEST_2));
	}
}
