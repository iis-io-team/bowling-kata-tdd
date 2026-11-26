package edu.se.bowling;

public class Game {

	private static final int ROLLS_IN_REGULAR_FRAME = 2;
	private static final int FRAMES_COUNT = 10;
	private static final int PINS_COUNT = 10;
	private static final int MAX_ROLLS_COUNT = 21;
	private int[] rolls = new int[MAX_ROLLS_COUNT];
	private int currentRoll = 0;

	public void roll(int pins) {
		rolls[currentRoll++] = pins;
	}

	public int score() {
		int score = 0;
		int roll = 0;
		for (int frame = 0; frame < FRAMES_COUNT; frame++) {
			if(rolls[roll] == PINS_COUNT) {
				score += PINS_COUNT + rolls[roll + 1] + rolls[roll + 2];
				roll += 1;
			} else if (isSpare(roll)) {
				score += PINS_COUNT + rolls[roll + ROLLS_IN_REGULAR_FRAME];
				roll += ROLLS_IN_REGULAR_FRAME;
			} else {
				score += rolls[roll] + rolls[roll + 1];
				roll += ROLLS_IN_REGULAR_FRAME;
			}
		}
		return score;
	}

	private boolean isSpare(int rollIdx) {
		return rolls[rollIdx] + rolls[rollIdx + 1] == PINS_COUNT;
	}
}
