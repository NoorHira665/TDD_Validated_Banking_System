package banking;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CommandStorage {
	private final List<String> invalidCommands = new ArrayList<>();
	private final Map<String, List<String>> validCommands = new HashMap<>();
	private Bank bank;

	public CommandStorage(Bank bank) {
		this.bank = bank;
	}

	public void addInvalidCommand(String command) {
		invalidCommands.add(command);
	}

	public List<String> returnInvalidCommands() {
		return invalidCommands;
	}

	public void addValidCommand(String command) {
		String[] commandArguments = command.split(" ");
		if (commandArguments[0].equalsIgnoreCase("withdraw") || commandArguments[0].equalsIgnoreCase("deposit")) {
			insertIntoValidCommandMap(validCommands, commandArguments[1], command);
		} else if (commandArguments[0].equalsIgnoreCase("transfer")) {
			insertIntoValidCommandMap(validCommands, commandArguments[1], command);
			insertIntoValidCommandMap(validCommands, commandArguments[2], command);
		}
	}

	private void insertIntoValidCommandMap(Map<String, List<String>> map, String accountID, String command) {
		if (map.get(accountID) != null) {
			map.get(accountID).add(command);
		} else if (map.get(accountID) == null) {
			map.put(accountID, new ArrayList<>());
			map.get(accountID).add(command);
		}
	}

	protected String getFormattedStatus(String accountID) {
		DecimalFormat decimalFormat = new DecimalFormat("0.00");
		decimalFormat.setRoundingMode(RoundingMode.FLOOR);
		Account account = bank.getAccountById(accountID);
		String formattedBalance = decimalFormat.format(account.getBalance());
		String formattedAPR = decimalFormat.format(account.getApr());
		return account.getAccountType() + " " + account.getID() + " " + formattedBalance + " " + formattedAPR;
	}

	public List<String> outputResult() {
		List<String> output = new ArrayList<>();
		for (String accountID : bank.getAccountOrder()) {
			output.add(getFormattedStatus(accountID));
			if (validCommands.get(accountID) != null) {
				output.addAll(validCommands.get(accountID));
			}
		}
		output.addAll(invalidCommands);
		return output;
	}

	public Map<String, List<String>> getValidCommands() {
		return validCommands;
	}

}
