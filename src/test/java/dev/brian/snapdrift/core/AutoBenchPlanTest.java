package dev.brian.snapdrift.core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.Test;

class AutoBenchPlanTest {
	@Test
	void expandsRepeatsInOrder() {
		List<AutoBenchPlan.Step> steps = AutoBenchPlan.parse("warmup20@20, rd20@20x3");
		assertEquals(List.of(
			new AutoBenchPlan.Step("warmup20", 20),
			new AutoBenchPlan.Step("rd20", 20),
			new AutoBenchPlan.Step("rd20", 20),
			new AutoBenchPlan.Step("rd20", 20)), steps);
	}

	@Test
	void renderDistanceIsOptional() {
		assertEquals(List.of(new AutoBenchPlan.Step("run", -1), new AutoBenchPlan.Step("run", -1)),
			AutoBenchPlan.parse("run@x2"));
	}

	@Test
	void namesContainingXDigitsAreNotRepeats() {
		assertEquals(List.of(new AutoBenchPlan.Step("box2", -1)), AutoBenchPlan.parse("box2"));
		assertEquals(List.of(new AutoBenchPlan.Step("dx12", -1)), AutoBenchPlan.parse("dx12"));
		assertEquals(List.of(new AutoBenchPlan.Step("runx3", -1)), AutoBenchPlan.parse("runx3"));
		assertEquals(List.of(new AutoBenchPlan.Step("dx12", 8), new AutoBenchPlan.Step("dx12", 8)),
			AutoBenchPlan.parse("dx12@8x2"));
	}

	@Test
	void renderDistanceAndRepeatsCombine() {
		assertEquals(List.of(new AutoBenchPlan.Step("rd8", 8), new AutoBenchPlan.Step("rd8", 8),
			new AutoBenchPlan.Step("rd8", 8)), AutoBenchPlan.parse("rd8@8x3"));
	}

	@Test
	void blankPlanIsEmpty() {
		assertEquals(List.of(), AutoBenchPlan.parse(""));
		assertEquals(List.of(), AutoBenchPlan.parse(null));
	}

	@Test
	void rejectsBadSteps() {
		assertThrows(IllegalArgumentException.class, () -> AutoBenchPlan.parse("rd@abc"));
		assertThrows(IllegalArgumentException.class, () -> AutoBenchPlan.parse("rd@1"));   // below vanilla minimum 2
		assertThrows(IllegalArgumentException.class, () -> AutoBenchPlan.parse("rd@40")); // above vanilla maximum 32
		assertThrows(IllegalArgumentException.class, () -> AutoBenchPlan.parse("@12"));
		assertThrows(IllegalArgumentException.class, () -> AutoBenchPlan.parse("rd@12x0"));
		assertThrows(IllegalArgumentException.class, () -> AutoBenchPlan.parse("rd@"));    // '@' with nothing after it
	}

	@Test
	void flightSecondsAreAtLeastOne() {
		assertEquals(60, AutoBenchPlan.flightSeconds(null, 60));
		assertEquals(60, AutoBenchPlan.flightSeconds(" ", 60));
		assertEquals(60, AutoBenchPlan.flightSeconds("abc", 60));
		assertEquals(45, AutoBenchPlan.flightSeconds("45", 60));
		assertEquals(1, AutoBenchPlan.flightSeconds("0", 60));
		assertEquals(1, AutoBenchPlan.flightSeconds("-5", 60));
	}
}
