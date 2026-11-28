package edu.se.bowling;

public class Game {

	private static final int MAX_ROLLS_COUNT = 21;
	private static final int FRAMES_COUNT = 10;
	private static final int PINS_COUNT = 10;
	private int[] rolls = new int[MAX_ROLLS_COUNT];
	private int currentRoll = 0;

	public void roll(int pins) {
		rolls[currentRoll ++] = pins;
	}

	public int score() {
		int score = 0;
		int roll = 0;
		for (int frame = 0; frame < FRAMES_COUNT; frame++) {
			if (isSpare(roll)) {
				score += spareBonus(roll);
			}
			score += rolls[roll] + rolls[roll + 1];
			roll += 2;
		}
		return score;
	}

	private int spareBonus(int firstRollInFrameIdx) {
		return rolls[firstRollInFrameIdx + 2];
	}

	private boolean isSpare(int firstRollInFrameIdx) {
		return rolls[firstRollInFrameIdx] + rolls[firstRollInFrameIdx + 1] == PINS_COUNT;
	}
}
