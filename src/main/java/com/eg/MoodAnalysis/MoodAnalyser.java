package com.eg.MoodAnalysis;

public class MoodAnalyser {
	private String msg;

	public MoodAnalyser(String msg) {
		this.msg = msg;
	}

	public void setMessage(String message) {
		this.msg = message;
	}

	public String analyseMood() throws MoodAnalyserException {
		try {
			if (msg == null || msg.trim().isEmpty()) {
				throw new MoodAnalyserException("Message cannot be null or empty");
			}

			if (msg.toLowerCase().contains("sad")) {
				return "Sad";
			} else {
				return "HAPPY";
			}
		} catch (NullPointerException e) {
			throw new MoodAnalyserException("Invalid: Null message");
		}
	}
}
