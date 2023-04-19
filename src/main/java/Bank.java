import java.util.HashMap;
import java.util.Map;

public class Bank {
	private Map<String, Object> accounts;

	Bank() {
		accounts = new HashMap<>();
	}

	public Map<String, Object> getAccounts() {
		return accounts;
	}

	public void addAccount(String accountId, Account account) {
		accounts.put(accountId, account);
	}
}
