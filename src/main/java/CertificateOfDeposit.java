public class CertificateOfDeposit extends Account {
	public CertificateOfDeposit(double apr, double balance) {
		super(apr);
		this.balance = balance;
	}

	@Override
	public double getMaxDeposit() {
		return -1;
	}

	@Override
	public String getAccountType() {
		return "cd";
	}
}
