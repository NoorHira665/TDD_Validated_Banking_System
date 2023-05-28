package banking;

public class TransferCommandValidator extends CommandValidator {

	private final double DEPOSIT_STRING_LENGTH = 4;

	public TransferCommandValidator(Bank bank) {
		super(bank);

	}

	public boolean validate(String[] inputString) {
		if (inputStringHasEnoughComponents(inputString) && AreBothAccountIDsValid(inputString)
				&& BothAccountsExist(inputString) && IsTransferAmountValid(inputString)
				&& AreTransferAccountTypesValid(inputString)) {
			return true;
		} else {
			return false;
		}
	}

	private boolean AreBothAccountIDsValid(String[] inputString) {
		if (isAccountIDValid(inputString[1]) && isAccountIDValid(inputString[2])) {
			return true;
		} else {
			return false;
		}

	}

	private boolean BothAccountsExist(String[] inputString) {
		if (bank.accountExistsByQuickID(inputString[1]) && bank.accountExistsByQuickID(inputString[2])) {
			return true;
		} else {
			return false;
		}

	}

	private boolean AreTransferAccountTypesValid(String[] inputString) {
		if ((bank.getAccountById(inputString[1]).getAccountType() == "checking account"
				|| bank.getAccountById(inputString[1]).getAccountType() == "savings account")
				&& (bank.getAccountById(inputString[2]).getAccountType() == "checking account"
						|| bank.getAccountById(inputString[2]).getAccountType() == "savings account")) {
			return true;
		} else {
			return false;
		}
	}

	private boolean IsTransferAmountValid(String[] inputString) {
		try {
			String transferAmount = inputString[3];
			double numTransfer = Double.parseDouble(transferAmount);
			if (numTransfer >= 0) {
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