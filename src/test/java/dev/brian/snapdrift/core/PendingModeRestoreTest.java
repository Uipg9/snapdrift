package dev.brian.snapdrift.core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

class PendingModeRestoreTest {
	@Test
	void roundTrips() {
		PendingModeRestore r = new PendingModeRestore("sp:C:\\saves\\Snapdrift Bench", "creative");
		assertEquals(r, PendingModeRestore.parse(r.serialize()));
	}

	@Test
	void badTextIsNull() {
		assertNull(PendingModeRestore.parse(null));
		assertNull(PendingModeRestore.parse(""));
		assertNull(PendingModeRestore.parse("only-one-line"));
		assertNull(PendingModeRestore.parse("world\n "));
	}
}
