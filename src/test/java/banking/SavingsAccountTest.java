package banking;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class SavingsAccountTest {
	@Test
	public void starting_balance_of_savings_account_is_zero() {
		SavingsAccount savingsAccount = new SavingsAccount(AccountTest.ID, AccountTest.APR);
		double actual = savingsAccount.getBalance();
		assertEquals(0, actual);

	}
}