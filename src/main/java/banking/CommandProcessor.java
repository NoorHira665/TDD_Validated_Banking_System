package banking;

public class CommandProcessor {

	public final Bank bank;
	private String accountType;

	public CommandProcessor(Bank bank) {
		this.bank = bank;
	}

	public void execute(String inputString) {
		String[] splitString = inputString.split(" ");
		accountType = splitString[0];
		if (accountType.equalsIgnoreCase("create")) {
			CreateCommandProcessor createCommandProcessor = new CreateCommandProcessor(bank);
			createCommandProcessor.execute(splitString);
		} else if (accountType.equalsIgnoreCase("deposit")) {
			DepositCommandProcessor depositCommandProcessor = new DepositCommandProcessor(bank);
			depositCommandProcessor.execute(splitString);
		}
	}
}
