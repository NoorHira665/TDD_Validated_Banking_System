import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CertificateOfDepositTest {
	CertificateOfDeposit certificateOfDeposit;

	@BeforeEach
	public void setUp() {
		certificateOfDeposit = new CertificateOfDeposit(AccountTest.APR, AccountTest.TEST_BALANCE);
	}

	@Test
	public void starting_balance_of_cd_is_given_starting_balance() {
		double actual = certificateOfDeposit.getBalance();
		assertEquals(AccountTest.TEST_BALANCE, actual);

	}

	@Test
	public void get_max_deposit() {
		double actual = -1;
		assertEquals(certificateOfDeposit.getMaxDeposit(), actual);
	}

}
