package edu.se.bowling;

public class Game {

	private int[] rolls = new int[21];
	private int currentFrame = 0;

	public void roll(int pins) {
		rolls[currentFrame++] = pins;
	}

	public int score() {
		int score = 0;
		for (int i = 0; i < 20; i++) {
			if(rolls[i] + rolls[i + 1] == 10) {
				score += rolls[i + 2];
			}
			score += rolls[i];
		}
		return score;
	}
}
