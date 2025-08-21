package com.eg.MoodAnalysis;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class MoodAnalysisApplication {

	public static void main(String[] args)  {

		SpringApplication.run(MoodAnalysisApplication.class, args);
        try {
            MoodAnalyser analyser1 = new MoodAnalyser("I am in Sad Mood");
            System.out.println(analyser1.analyseMood());

            MoodAnalyser analyser2 = new MoodAnalyser("I am in Happy Mood");
            System.out.println(analyser2.analyseMood());

            MoodAnalyser analyser3 = new MoodAnalyser(null);
            System.out.println(analyser3.analyseMood());

        } catch (MoodAnalyserException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // user input
        Scanner scanner = new Scanner(System.in);
        System.out.print("Please tell us how you feel now (HAPPY/SAD): ");
        String userInput = scanner.nextLine();

        try {
            MoodAnalyser m3 = new MoodAnalyser(userInput);
            System.out.println("Detected Mood: " + m3.analyseMood());
        } catch (MoodAnalyserException e) {
            System.out.println("Invalid user input: " + e.getMessage());
        }

        scanner.close();
    }

}

