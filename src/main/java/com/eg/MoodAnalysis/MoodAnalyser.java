package com.eg.MoodAnalysis;

public class MoodAnalyser {
	private String message;

	public MoodAnalyser(String msg) {
		this.message = msg;
	}
	public MoodAnalyser(){}

	public void setMessage(String message) {
		this.message = message;
	}

	public String analyseMood() throws MoodAnalyserException {
		try {
			if (message == null || message.trim().isEmpty()) {
				throw new MoodAnalyserException("Message cannot be null or empty");
			}

			if (message.toLowerCase().contains("sad")) {
				return "SAD";
			} else {
				return "HAPPY";
			}
		} catch (NullPointerException e) {
			throw new MoodAnalyserException("Invalid Mood: Null message");
		}
	}
}
