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

	public void addAccount(String accountId, Account account) {
		accounts.put(accountId, account);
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

	public String getAccountID(Account account) {
		for (Map.Entry<String, Account> entry : accounts.entrySet()) {
			if (entry.getValue() == account) {
				return entry.getKey();
			}
		}
		return null;
	}
}
