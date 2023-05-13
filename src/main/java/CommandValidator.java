public class CommandValidator {

	public Bank bank;

	public CommandValidator(Bank bank) {
		this.bank = bank;
	}

	public boolean isAccountIDValid(String idString) {
		if (idString.matches("\\d+") && idString.length() == 8) {
			return true;
		}
		return false;
	}

	public boolean inputStringHasEnoughComponents(String[] inputString) {
		return (inputString.length >= 4);
	}

	public boolean validate(String inputString) {
		String[] inputSplit = inputString.split("\\s");
		if (inputSplit[0].equalsIgnoreCase("create")) {
			CreateCommandValidator createCommandValidator = new CreateCommandValidator(bank);
			return createCommandValidator.validate(inputSplit);
		} else if (inputSplit[0].equalsIgnoreCase("deposit")) {
			DepositCommandValidator depositCommandValidator = new DepositCommandValidator(bank);
			return depositCommandValidator.validate(inputSplit);
		} else {
			return false;
		}
	}
}