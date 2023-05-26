package banking;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class DepositCommandProcessorTest {
	private final double DEPOSIT_AMOUNT_TEST = 100;
	private final double ACCOUNT_STARTING_BALANCE = 500;
	private final String ID_TEST = "12345678";
	private final String ID_TEST_2 = "87654321";
	private final double APR_TEST = 1.0;

	private CommandProcessor commandProcessor;
	private Bank bank;

	@BeforeEach
	void setup() {
		bank = new Bank();
		commandProcessor = new CommandProcessor(bank);
		bank.openCheckingAccount(ID_TEST, APR_TEST);
		bank.openSavingsAccount(ID_TEST_2, APR_TEST);

	}

	@Test
	void deposit_into_empty_checking_account() {
		String inputString = "deposit 12345678 100";
		commandProcessor.execute(inputString);
		assertEquals(DEPOSIT_AMOUNT_TEST, bank.getAccountById(ID_TEST).getBalance());
	}

	@Test
	void deposit_into_non_empty_checking_account() {
		bank.addMoneyThroughBank(ID_TEST, ACCOUNT_STARTING_BALANCE);
		String inputString = "deposit 12345678 100";
		commandProcessor.execute(inputString);
		assertEquals(ACCOUNT_STARTING_BALANCE + DEPOSIT_AMOUNT_TEST, bank.getAccounts().get(ID_TEST).getBalance());
	}

	@Test
	void can_deposit_into_empty_savings_account() {
		String inputString = "deposit 87654321 1000";
		commandProcessor.execute(inputString);
		assertEquals(1000, bank.getAccounts().get(ID_TEST_2).getBalance());
	}

	@Test
	void deposit_into_non_empty_savings_account() {
		bank.addMoneyThroughBank(ID_TEST_2, ACCOUNT_STARTING_BALANCE);
		String inputString = "deposit 87654321 100";
		commandProcessor.execute(inputString);
		assertEquals(ACCOUNT_STARTING_BALANCE + DEPOSIT_AMOUNT_TEST, bank.getAccounts().get(ID_TEST_2).getBalance());
	}

	@Test
	void deposit_into_checking_account_twice() {
		String inputString = "deposit 12345678 100";
		commandProcessor.execute(inputString);
		String inputString2 = "deposit 12345678 100";
		commandProcessor.execute(inputString2);
		assertEquals(DEPOSIT_AMOUNT_TEST * 2, bank.getAccounts().get(ID_TEST).getBalance());
	}

}
