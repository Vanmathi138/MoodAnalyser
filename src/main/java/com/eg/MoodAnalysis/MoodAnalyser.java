package com.eg.MoodAnalysis;

public class MoodAnalyser {
	private String message;

	public MoodAnalyser(String message) {
		this.message = message;
	}

	public String analyseMood() throws MoodAnalyserException {
		try {
			if (message == null) {
				throw new MoodAnalyserException(MoodAnalyserException.ExceptionType.NULL_MOOD, "Mood cannot be NULL");
			}
			if (message.isEmpty()) {
				throw new MoodAnalyserException(MoodAnalyserException.ExceptionType.EMPTY_MOOD, "Mood cannot be EMPTY");
			}
			if (message.toLowerCase().contains("sad")) {
				return "SAD";
			} else {
				return "HAPPY";
			}
		} catch (NullPointerException e) {
			throw new MoodAnalyserException(MoodAnalyserException.ExceptionType.NULL_MOOD, "Mood is NULL");
		}
	}
}
