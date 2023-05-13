import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class DepositCommandValidatorTest {
	CommandValidator commandValidator;
	SavingsAccount savingsAccountTest;
	Bank bank;

	@BeforeEach
	void setUp() {
		bank = new Bank();
		savingsAccountTest = new SavingsAccount(0.1);
		commandValidator = new CommandValidator(bank);
	}

	@Test
	void deposit_command_is_valid() {
		bank.addAccount("12345678", savingsAccountTest);
		boolean actual = commandValidator.validate("deposit 12345678 5");
		assertTrue(actual);
	}

}
