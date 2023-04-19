import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AccountTest {
	CheckingAccount checkingAccount;

	@BeforeEach
	public void setUp() {
		checkingAccount = new CheckingAccount(2.1);
	}

	@Test
	public void starting_balance_of_account_is_zero() {
		double actual = checkingAccount.getBalance();
		assertEquals(0, actual);
	}

	@Test
	public void money_can_be_deposited_to_account() {
		checkingAccount.depositMoney(200);
		double actual = checkingAccount.getBalance();
		assertEquals(200, actual);
	}

	@Test
	public void money_can_be_withdrawn_from_account() {
		checkingAccount.depositMoney(200);
		checkingAccount.withdrawMoney(100.5);
		double actual = checkingAccount.getBalance();
		assertEquals(99.5, actual);
	}

	@Test
	public void withdrawing_more_than_balance_returns_zero() {
		checkingAccount.depositMoney(200);
		checkingAccount.withdrawMoney(300.5);
		double actual = checkingAccount.getBalance();
		assertEquals(0, actual);
	}

	@Test
	public void can_deposit_twice_in_account() {
		checkingAccount.depositMoney(200);
		checkingAccount.depositMoney(300.23);
		double actual = checkingAccount.getBalance();
		assertEquals(500.23, actual);
	}

	@Test
	public void can_withdraw_twice_from_account() {
		checkingAccount.depositMoney(600.23);
		checkingAccount.withdrawMoney(200);
		checkingAccount.withdrawMoney(300.23);
		double actual = checkingAccount.getBalance();
		assertEquals(100, actual);
	}

	@Test
	public void account_apr_is_supplied_value() {
		double actual = checkingAccount.getApr();
		assertEquals(2.1, actual);

	}

}