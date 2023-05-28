package banking;

public class PassTimeCommandProcessor extends CommandProcessor {
	public PassTimeCommandProcessor(Bank bank) {
		super(bank);
	}

	void execute(String[] commandArguments) {
		int months = Integer.parseInt(commandArguments[1]);
		bank.passTime(months);
	}

}
