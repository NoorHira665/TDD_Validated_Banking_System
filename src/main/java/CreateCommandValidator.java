public class CreateCommandValidator extends CommandValidator {

	public CreateCommandValidator(Bank bank) {
		super(bank);
	}

	boolean validate(String[] inputString) {
		if (inputStringHasEnoughComponents(inputString) && isAccountTypeValid(inputString[1])
				&& isAccountIDValid(inputString[2]) && isAccountAPRValid(inputString[3])) {
			if (inputString[1].equalsIgnoreCase("cd")) {
				return IsCdAccountValid(inputString);
			}
			return true;
		} else {
			return false;
		}
	}

	@Override
	public boolean isAccountIDValid(String idString) {
		boolean isParentValid = super.isAccountIDValid(idString);
		if (isParentValid && bank.accountExistsByQuickID(idString) == false) {
			return true;
		} else {
			return false;
		}
	}

	private boolean IsCdAccountValid(String[] inputString) {
		if (inputString.length != 5) {
			return false;
		} else {
			return IsCdAccountStartingBalanceValid(inputString[4]);
		}

	}

	private boolean IsCdAccountStartingBalanceValid(String inputBalance) {
		try {
			double numBalance = Double.parseDouble(inputBalance);
			if (numBalance >= 1000 && numBalance <= 10000) {
				return true;
			} else {
				return false;
			}
		} catch (NumberFormatException e) {
			return false;
		}
	}

	private boolean isAccountAPRValid(String inputApr) {
		try {
			double numApr = Double.parseDouble(inputApr);
			if (numApr >= 0 && numApr <= 10) {
				return true;
			} else {
				return false;
			}
		} catch (NumberFormatException e) {
			return false;
		}

	}

	private boolean isAccountTypeValid(String accountType) {
		if (accountType.equalsIgnoreCase("checking") || accountType.equalsIgnoreCase("savings")
				|| accountType.equalsIgnoreCase("cd")) {
			return true;
		}
		return false;
	}

}
