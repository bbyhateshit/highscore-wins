package com.pluralsight;

import java.util.Scanner;

public class HighScoreWins {

    public static void main(String[] args) {
        Scanner scanner;
        scanner = new Scanner(System.in);

        System.out.println("=== High Score Wins ===");
        System.out.print("Enter game score (format: Home:Visitor|21:9): ");
        String input = scanner.nextLine().trim();

//  ( | ) TO SEPARATE TEAM NAMES FROM SCORES
        String[] parts = input.split("\\|");

        if (parts.length != 2) {
            System.out.println("Invalid input format. Expected: Home:Visitor|21:9");
            return;
        }
// SPLITS TEAMS ON COLON ( : )
        String[] teams = parts[0].split(":");

// SPLITS SCORES ON COLON ( : )
        String[] scores = parts[1].split(":");

        if (teams.length != 2 || scores.length != 2) {
            System.out.println("Invalid input format. Expected: Home:Visitor|21:9");
            return;
        }



    }
}