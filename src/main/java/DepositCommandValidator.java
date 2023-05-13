public class DepositCommandValidator extends CommandValidator {

	private final double MIN_DEPOSIT = 0;
	private final double DEPOSIT_STRING_LENGTH = 3;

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
			String depositAmount = inputString[2];
			String accountID = inputString[1];
			double numDeposit = Double.parseDouble(depositAmount);
			if (numDeposit >= MIN_DEPOSIT && numDeposit <= bank.getAccountById(accountID).getMaxDeposit()) {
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
		if (inputString.length == DEPOSIT_STRING_LENGTH) {
			return true;
		} else {
			return false;
		}
	}
}