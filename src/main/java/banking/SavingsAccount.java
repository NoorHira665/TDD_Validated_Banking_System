package banking;

public class SavingsAccount extends Account {
	public SavingsAccount(String ID, double apr) {
		super(ID, apr);
	}

	@Override
	public boolean isDepositAmountValid(double amount) {
		if (amount >= 0 && amount <= 2500.0) {
			return true;
		} else {
			return false;
		}
	}

	@Override
	public boolean isWithdrawalAmountValid(double amount) {
		if (amount >= 0 && amount <= 1000.0) {
			return true;
		} else {
			return false;
		}
	}

	@Override
	public String getAccountType() {
		return "savings account";
	}

}
