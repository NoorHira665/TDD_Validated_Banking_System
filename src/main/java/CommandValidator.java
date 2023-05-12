public class CommandValidator {

	public boolean isAccountIDValid(String idString) {
		if (idString.matches("\\d+") && idString.length() == 8) {
			return true;
		}
		return false;
	}

	public boolean validate(String inputString) {
		String[] inputSplit = inputString.split("\\s");
		if (inputSplit[0].equalsIgnoreCase("create")) {
			CreateCommandValidator validator = new CreateCommandValidator();
			return validator.validate(inputSplit);

		}
		return false;
	}

}
