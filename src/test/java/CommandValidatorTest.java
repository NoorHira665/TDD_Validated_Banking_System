import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CommandValidatorTest {
	CommandValidator commandValidator;

	@BeforeEach
	void setUp() {
		commandValidator = new CommandValidator();
	}

	@Test
	void valid_command() {
		boolean actual = commandValidator.validate("create savings 12345678 0.0");
		assertTrue(actual);
	}

	@Test
	void account_type_command_is_case_insensitive() {
		boolean actual = commandValidator.validate("create sAVinGs 12345678 0.0");
		assertTrue(actual);
	}

	@Test
	void account_type_is_valid() {
		boolean actual = commandValidator.validate("create checking 12345678 0.0");
		assertTrue(actual);
	}

	@Test
	void account_type_does_not_accept_typos() {
		boolean actual = commandValidator.validate("create checkring 12345678 0.0");
		assertFalse(actual);
	}
}
