public class CommandValidator {

	private Bank bank;

	public CommandValidator(Bank bank) {
		this.bank = bank;
	}

	public boolean isAccountIDValid(String idString) {
		if (idString.matches("\\d+") && idString.length() == 8 && bank.accountExistsByQuickID(idString) == false) {
			return true;
		}
		return false;
	}

	public boolean validate(String inputString) {
		String[] inputSplit = inputString.split("\\s");
		if (inputSplit[0].equalsIgnoreCase("create")) {
			CreateCommandValidator validator = new CreateCommandValidator(bank);
			return validator.validate(inputSplit);

		}
		return false;
	}

}
