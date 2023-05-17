import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CommandProcessorTest {

	private final String ID_TEST = "12345678";
	private CommandProcessor commandProcessor;
	private Bank bank;

	@BeforeEach
	void setup() {
		bank = new Bank();
		commandProcessor = new CommandProcessor(bank);
	}

	@Test
	void create_checking_account() {
		String inputString = "create checking 12345678 2.0";
		commandProcessor.execute(inputString);
		String actualID = ID_TEST;
	}
}
