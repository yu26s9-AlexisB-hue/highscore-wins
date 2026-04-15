package com.pluralsight;

import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args){
        // string contains"team1|team2|team1Score|team2Score
        String gameScore = "Slytherin:Gryffindor|23:59";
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
