package edu.se.bowling;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

public class BowlingGameTest {

	private Game g;

	@BeforeEach
	public void setUp() throws Exception {
		g = new Game();
	}

	@Test
	public void testGutterGameScoresZero() {
		rollMany(20, 0);
		assertEquals(0, g.score());
	}

	@Test
	public void testAllOnesGameScores20() {
		rollMany(20, 1);
		assertEquals(20, g.score());
	}
	
	private void rollMany(int rollsCount, int pins) {
		for (int i = 0; i < rollsCount; i++) {
			g.roll(pins);
		}
	}
}

