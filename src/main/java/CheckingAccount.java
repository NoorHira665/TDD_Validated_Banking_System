public class CheckingAccount extends Account {
	public CheckingAccount(double apr) {
		super(apr);
	}

	@Override
	public double getMaxDeposit() {
		return 1000;
	}

	@Override
	public String getAccountType() {
		return "checking account";
	}
}
