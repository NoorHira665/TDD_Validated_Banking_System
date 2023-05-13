public class DepositCommandValidator extends CommandValidator {
	public DepositCommandValidator(Bank bank) {
		super(bank);

	}

	boolean validate(String[] inputString) {
		if (isAccountIDValid(inputString[1]) && bank.accountExistsByQuickID("12345678")) {
			return true;
		} else {
			return false;
		}
	}
}