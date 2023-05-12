import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CreateCommandValidatorTest {
	CommandValidator commandValidator;

	@BeforeEach
	void setUp() {
		commandValidator = new CommandValidator();
	}

	@Test
	void account_type_command_is_valid() {
		boolean actual = commandValidator.validate("create cd 12345678 0.0");
		assertTrue(actual);
	}

	@Test
	void account_type_command_is_case_insensitive() {
		boolean actual = commandValidator.validate("create checkInG 12345678 0.0");
		assertTrue(actual);
	}

	@Test
	void account_type_only_accepts_chars() {
		boolean actual = commandValidator.validate("create check23ing 12345678 0.0");
		assertFalse(actual);
	}

	@Test
	void account_type_does_not_accept_typos() {
		boolean actual = commandValidator.validate("create checkring 12345678 0.0");
		assertFalse(actual);
	}

	@Test
	void account_APR_valid() {
		boolean actual = commandValidator.validate("create checking 12345678 4.0");
		assertTrue(actual);
	}

	@Test
	void account_APR_accepts_lower_limit() {
		boolean actual = commandValidator.validate("create checking 12345678 0");
		assertTrue(actual);
	}

	@Test
	void account_APR_accepts_upper_limit() {
		boolean actual = commandValidator.validate("create checking 12345678 10");
		assertTrue(actual);
	}

	@Test
	void account_APR_not_below_0() {
		boolean actual = commandValidator.validate("create checking 12345678 -1");
		assertFalse(actual);
	}

	@Test
	void account_APR_not_above_10() {
		boolean actual = commandValidator.validate("create checking 12345678 11");
		assertFalse(actual);
	}

	@Test
	void account_APR_does_not_contain_chars() {
		boolean actual = commandValidator.validate("create checking 12345678 1a");
		assertFalse(actual);
	}
}
