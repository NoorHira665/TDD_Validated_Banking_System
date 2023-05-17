public class SavingsAccount extends Account {
	public SavingsAccount(double apr) {
		super(apr);
	}

	@Override
	public double getMaxDeposit() {
		return 2500.0;
	}

	@Override
	public String getAccountType() {
		return "savings account";
	}

}
