package com.pluralsight;

import java.util.regex.Pattern;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        // string contains"team1|team2|team1Score|team2Score
        System.out.print("What is your team1:team2|score1:score2? ");
        String gameScore = scanner.nextLine();
        String[] team = gameScore.split("[:|]");

        if(team.length != 4){
            System.out.println("Invalid entry.");
            return;
        }

        //computing the code
        String team1 = team[0];
        String team2 = team[1];
        double score1 = Double.parseDouble(team[2]);
        double score2 = Double.parseDouble(team[3]);


        // the code outputs
        if (score1 > score2){
            System.out.println(team1 + " wins!");
        } else if (score1 < score2){
            System.out.println(team2 + " wins!");
        }else if (score1 == score2){
            System.out.println("It's a tie!!");
        }else{
            System.out.println("Invalid entry.");
        }
    }
}
