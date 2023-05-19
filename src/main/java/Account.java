public abstract class Account {
	protected double balance;
	private double apr;

	public Account(double apr) {
		this.apr = apr;
		this.balance = 0;
	}

	public double getBalance() {
		return balance;
	}

	public void depositMoney(double moneyToDeposit) {
		balance = balance + moneyToDeposit;
	}

	public void withdrawMoney(double moneyToWithdraw) {
		balance = balance - moneyToWithdraw;
		if (balance < 0) {
			balance = 0;
		}
	}

	public double getApr() {
		return apr;
	}

	public abstract String getAccountType();

	public abstract double getMaxDeposit();

}