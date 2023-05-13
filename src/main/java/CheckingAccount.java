public class CheckingAccount extends Account {
	public CheckingAccount(double apr) {
		super(apr);
	}

	@Override
	public double getMaxDeposit() {
		return 1000;
	}
}
