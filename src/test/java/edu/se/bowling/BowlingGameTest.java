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
	
	@Test
	public void testSpareGameScoresSpareBonus() {
		rollSpare();
		g.roll(3);
		rollMany(17, 0);
		assertEquals(16, g.score());
	}

	@Test
	public void testNoSpareGameScoresNoBonus() {
		g.roll(0);
		g.roll(5);
		g.roll(5);
		g.roll(3);
		rollMany(16, 0);
		assertEquals(13, g.score());
	}
	
	@Test
	public void testStrikeGameScoresStrikeBonus() {
		rollStrike();
		g.roll(3); 
		g.roll(4);
		rollMany(16, 0);
		assertEquals(24, g.score());
	}

	private void rollStrike() {
		g.roll(10);
	}
	
	private void rollSpare() {
		g.roll(5);
		g.roll(5);
	}
	
	private void rollMany(int rollsCount, int pins) {
		for (int i = 0; i < rollsCount; i++) {
			g.roll(pins);
		}
	}
}

