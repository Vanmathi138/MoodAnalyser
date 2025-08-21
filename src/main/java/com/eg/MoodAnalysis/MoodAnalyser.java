package com.eg.MoodAnalysis;

public class MoodAnalyser {
	private String msg;

	public MoodAnalyser(String msg) {
		this.msg = msg;
	}
	public MoodAnalyser(){}

	public void setMessage(String message) {
		this.msg = message;
	}

	public String analyseMood() {

			if (msg == null || msg.trim().isEmpty()) {
				return "Happy";
			}

			if (msg.toLowerCase().contains("sad")) {
				return "Sad";
			} else {
				return "Happy";
			}
	}
}
