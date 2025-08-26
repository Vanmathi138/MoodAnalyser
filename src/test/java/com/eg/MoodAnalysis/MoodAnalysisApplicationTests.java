package com.eg.MoodAnalysis;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class MoodAnalysisApplicationTests {

	@Test
	public void sadMood() throws MoodAnalyserException {
		MoodAnalyser m1 = new MoodAnalyser("I'm in sad mood");
		String isSad = m1.analyseMood();
		assertEquals("SAD",isSad);
	}

	@Test
	public void happyMood() throws MoodAnalyserException{
		MoodAnalyser m2 = new MoodAnalyser("I'm in happy mood");
		String happy = m2.analyseMood();
		assertEquals("HAPPY",happy);
	}

	@Test
	public void nullMood() throws MoodAnalyserException {
		MoodAnalyser m1 = new MoodAnalyser("");
		String nullMood = m1.analyseMood();
		assertEquals("HAPPY",nullMood);
	}
}
