import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class DepositCommandValidatorTest {
	CommandValidator commandValidator;
	SavingsAccount savingsAccountTest;
	CheckingAccount checkingAccountTest;
	Bank bank;

	@BeforeEach
	void setUp() {
		bank = new Bank();
		savingsAccountTest = new SavingsAccount(0.1);
		checkingAccountTest = new CheckingAccount(2);
		commandValidator = new CommandValidator(bank);
		bank.addAccount("12345678", savingsAccountTest);
		bank.addAccount("11111111", checkingAccountTest);
	}

	@Test
	void deposit_command_is_valid() {
		boolean actual = commandValidator.validate("deposit 12345678 2500");
		assertTrue(actual);
	}

	@Test
	void deposit_command_does_not_have_enough_components() {
		boolean actual = commandValidator.validate("deposit 2500");
		assertFalse(actual);
	}

	@Test
	void deposit_command_has_extra_components() {
		boolean actual = commandValidator.validate("deposit 12345678 2500 43");
		assertFalse(actual);
	}

	@Test
	void deposit_command_is_case_insensitive() {
		boolean actual = commandValidator.validate("dePOsit 12345678 2500");
		assertTrue(actual);
	}

	@Test
	void deposit_command_cannot_have_typos() {
		boolean actual = commandValidator.validate("dep0sit 12345678 2500");
		assertFalse(actual);
	}

	@Test
	void deposit_command_needs_to_exist() {
		boolean actual = commandValidator.validate("12345678 2500");
		assertFalse(actual);
	}

	@Test
	void deposit_command_cant_have_whitespace_before_it() {
		boolean actual = commandValidator.validate("  deposit 12345678 2500");
		assertFalse(actual);
	}

	@Test
	void deposit_command_cant_have_whitespace_between() {
		boolean actual = commandValidator.validate("deposit   12345678 2500");
		assertFalse(actual);
	}

	@Test
	void deposit_amount_cant_be_negative() {
		boolean actual = commandValidator.validate("deposit 12345678 -1");
		assertFalse(actual);
	}

	@Test
	void deposit_amount_cant_be_more_than_max_value_for_savings() {
		boolean actual = commandValidator.validate("deposit 12345678 2501");
		assertFalse(actual);
	}

	@Test
	void deposit_amount_accepts_max_value_for_savings() {
		boolean actual = commandValidator.validate("deposit 12345678 2500");
		assertTrue(actual);
	}

	@Test
	void deposit_amount_accepts_below_max_value_for_savings() {
		boolean actual = commandValidator.validate("deposit 12345678 2499");
		assertTrue(actual);
	}

	@Test
	void deposit_amount_cant_be_more_than_max_value_for_checking() {
		boolean actual = commandValidator.validate("deposit 11111111 1001");
		assertFalse(actual);
	}

	@Test
	void deposit_amount_accepts_max_value_for_checking() {
		boolean actual = commandValidator.validate("deposit 11111111 1000");
		assertTrue(actual);
	}

	@Test
	void deposit_amount_accepts_below_max_value_for_checking() {
		boolean actual = commandValidator.validate("deposit 12345678 999");
		assertTrue(actual);
	}

	@Test
	void deposit_amount_must_be_digits() {
		boolean actual = commandValidator.validate("deposit 12345678 2dv0");
		assertFalse(actual);
	}

	@Test
	void deposit_amount_can_be_zero() {
		boolean actual = commandValidator.validate("deposit 12345678 0");
		assertTrue(actual);
	}

	@Test
	void cd_cannot_deposit() {
		CertificateOfDeposit cd = new CertificateOfDeposit(2, 100);
		bank.addAccount("87654321", cd);
		boolean actual = commandValidator.validate("deposit 87654321 10");
		assertFalse(actual);
	}

	@Test
	void cant_deposit_without_adding_account_in_bank() {
		boolean actual = commandValidator.validate("deposit 22222222 100");
		assertFalse(actual);
	}
}
