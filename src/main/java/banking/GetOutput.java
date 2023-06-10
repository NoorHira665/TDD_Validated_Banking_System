package banking;

import java.util.ArrayList;
import java.util.List;

public class GetOutput {

	private Bank bank;
	private CommandStorage commandStorage;

	public GetOutput(Bank bank) {
		this.bank = bank;
	}

	public List<String> getOutput() {
		List<String> output = new ArrayList<>();
		for (String accountID : bank.getAccountOrder()) {
			output.add(commandStorage.formatAccountStatus(accountID));
			if (commandStorage.getValidCommands().get(accountID) != null) {
				output.addAll(commandStorage.getValidCommands().get(accountID));
			}
		}
		output.addAll(commandStorage.returnInvalidCommands());
		return output;
	}
}
