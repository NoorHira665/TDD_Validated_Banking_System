public class CommandValidator {

	private boolean IsAccountTypeValid(String accountType) {
		if (accountType.equalsIgnoreCase("checking") || accountType.equalsIgnoreCase("savings")
				|| accountType.equalsIgnoreCase("cd")) {
			return true;
		}
		return false;
	}

	public boolean validate(String inputString) {
		String[] words = inputString.split("\\s");
		if (IsAccountTypeValid(words[1])) {
			return true;
		}
		return false;

	}
}
