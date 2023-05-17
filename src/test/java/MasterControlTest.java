import org.junit.jupiter.api.BeforeEach;

public class MasterControlTest {
	MasterControl mastercontrol;

	@BeforeEach
	void setUp() {
		Bank bank = new Bank();
		mastercontrol = new MasterControl(new CommandValidator(bank), new CommandProcessor(bank), new CommandStorage());
	}
}
