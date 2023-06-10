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

	public void addValidCommand(String inputString) {
		String[] splitString = inputString.split(" ");
		String formattedValidCommand = formatValidCommand(splitString);
		if (splitString[0].equalsIgnoreCase("withdraw") || splitString[0].equalsIgnoreCase("deposit")) {
			insertIntoValidCommandMap(validCommands, splitString[1], formattedValidCommand);
		} else if (splitString[0].equalsIgnoreCase("transfer")) {
			insertIntoValidCommandMap(validCommands, splitString[1], formattedValidCommand);
			insertIntoValidCommandMap(validCommands, splitString[2], formattedValidCommand);
		} else if (splitString[0].equalsIgnoreCase("create")) {
			if (validCommands.containsKey(splitString[2])) {
				validCommands.remove(splitString[2]);
			}
		}
	}

	public Map<String, List<String>> getValidCommands() {
		return validCommands;
	}

	private void insertIntoValidCommandMap(Map<String, List<String>> validCommands, String accountID, String command) {
		if (validCommands.containsKey(accountID)) {
			validCommands.get(accountID).add(command);
		} else {
			validCommands.put(accountID, new ArrayList<>());
			validCommands.get(accountID).add(command);
		}
	}

	protected String formatAccountStatus(String accountID) {
		DecimalFormat decimalFormat = new DecimalFormat("0.00");
		decimalFormat.setRoundingMode(RoundingMode.FLOOR);

		Account account = bank.getAccountById(accountID);
		double balance = account.getBalance();
		double apr = account.getApr();
		String formattedBalance = decimalFormat.format(balance);
		String formattedAPR = decimalFormat.format(apr);
		return account.getAccountType() + " " + account.getID() + " " + formattedBalance + " " + formattedAPR;
	}

	protected String formatValidCommand(String[] validCommand) {
		String firstWord = validCommand[0];
		String formattedFirstWord = firstWord.substring(0, 1).toUpperCase() + firstWord.substring(1).toLowerCase();

		StringBuilder formattedString = new StringBuilder(formattedFirstWord);
		for (int i = 1; i < validCommand.length; i++) {
			formattedString.append(" ").append(validCommand[i]);
		}
		return formattedString.toString();
	}

	public List<String> outputResult() {
		List<String> output = new ArrayList<>();
		for (String accountID : bank.getAccountOrder()) {
			String formattedStatus = formatAccountStatus(accountID);
			output.add(formattedStatus);
			if (validCommands.containsKey(accountID)) {
				output.addAll(validCommands.get(accountID));
			}
		}
		output.addAll(invalidCommands);
		return output;
	}

}
