package com.eg.MoodAnalysis;

public class MoodAnalyserException extends Exception{
	private MoodErrorType type;

	public MoodAnalyserException(MoodErrorType type, String message) {
		super(message);
		this.type = type;
	}

	public MoodErrorType getType() {
		return type;
	}

}
