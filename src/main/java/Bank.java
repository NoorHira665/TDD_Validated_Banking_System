import java.util.HashMap;
import java.util.Map;

public class Bank {
	private Map<String, Account> accounts;
	private String accountID;

	Bank() {
		accounts = new HashMap<>();
	}

	public Map<String, Account> getAccounts() {
		return accounts;
	}

	// public void addAccount(String accountId, Account account) {
	// accounts.put(accountId, account);
	// }
	void openCheckingAccount(String id, double apr) {
		CheckingAccount account = new CheckingAccount(id, apr);
		accounts.put(id, account);
	}

	void openSavingsAccount(String id, double apr) {
		SavingsAccount account = new SavingsAccount(id, apr);
		accounts.put(id, account);
	}

	void openCDAccount(String id, double apr, double balance) {
		CertificateOfDeposit account = new CertificateOfDeposit(id, apr, balance);
		accounts.put(id, account);
	}

	public void addMoneyThroughBank(String accountId, double amount) {
		accounts.get(accountId).depositMoney(amount);
	}

	public void withdrawMoneyThroughBank(String accountId, double amount) {
		accounts.get(accountId).withdrawMoney(amount);
	}

	public boolean accountExistsByQuickID(String accountId) {
		if (accounts.get(accountId) != null) {
			return true;
		} else {
			return false;
		}
	}

	public Account getAccountById(String accountId) {
		return accounts.get(accountId);
	}

}
