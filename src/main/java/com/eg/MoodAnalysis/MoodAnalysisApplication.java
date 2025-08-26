package com.eg.MoodAnalysis;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class MoodAnalysisApplication {

	public static void main(String[] args)  {

		SpringApplication.run(MoodAnalysisApplication.class, args);
        String[] testInputs = {"I am in Sad Mood", "I am in Happy Mood", null, ""};

        for (String input : testInputs) {
            try {
                MoodAnalyser analyser = new MoodAnalyser(input);
                System.out.println(analyser.analyseMood());
            } catch (MoodAnalyserException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

    }

}

