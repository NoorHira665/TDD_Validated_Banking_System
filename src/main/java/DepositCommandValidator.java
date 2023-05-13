public class DepositCommandValidator extends CommandValidator {
	public DepositCommandValidator(Bank bank) {
		super(bank);

	}

	boolean validate(String[] inputString) {
		if (inputStringHasEnoughComponents(inputString) && isAccountIDValid(inputString[1])
				&& bank.accountExistsByQuickID(inputString[1]) && IsDepositAmountValid(inputString)) {
			return true;
		} else {
			return false;
		}
	}

	private boolean IsDepositAmountValid(String[] inputString) {
		try {
			double numDeposit = Double.parseDouble(inputString[2]);
			if (numDeposit >= 0 && numDeposit <= bank.getAccountById(inputString[1]).getMaxDeposit()) {
				return true;
			} else {
				return false;
			}
		} catch (NumberFormatException e) {
			return false;
		}
	}

	@Override
	public boolean inputStringHasEnoughComponents(String[] inputString) {
		if (inputString.length == 3) {
			return true;
		} else {
			return false;
		}
	}
}