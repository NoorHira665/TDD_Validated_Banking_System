public class CreateCommandProcessor extends CommandProcessor {
	String accountType;
	String accountID;
	String accountAPR;
	double numAPR;
	double numBalance;

	public CreateCommandProcessor(Bank bank) {
		super(bank);
	}

	public void execute(String[] splitString) {
		accountType = splitString[1];
		accountID = splitString[2];
		accountAPR = splitString[3];
		numAPR = Double.parseDouble(accountAPR);
		if (accountType.equalsIgnoreCase("checking")) {
			CheckingAccount checkingAccount = new CheckingAccount(numAPR);
			bank.addAccount(accountID, checkingAccount);
		} else if (accountType.equalsIgnoreCase("savings")) {
			SavingsAccount savingsAccount = new SavingsAccount(numAPR);
			bank.addAccount(accountID, savingsAccount);
		} else if (accountType.equalsIgnoreCase("cd")) {
			numBalance = Double.parseDouble(splitString[4]);
			CertificateOfDeposit certificateOfDeposit = new CertificateOfDeposit(numAPR, numBalance);
			bank.addAccount(accountID, certificateOfDeposit);
		}
	}
}
