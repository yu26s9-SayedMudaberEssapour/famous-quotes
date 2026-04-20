package com.pluralsight;

import java.util.Random;
import java.util.Scanner;

public class FamousQuotes {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        String[] quotes = {
                "Do not be a slave to others when Allah has created you free.",
                "He who has a thousand friends has not a friend to spare, and he who has one enemy will meet him everywhere.",
                "Patience is of two kinds: patience over what pains you, and patience against what you covet.",
                "Your remedy is within you, but you do not sense it. Your sickness is from you, but you do not perceive it.",
                "A person’s worth is in accordance with his ambition.",
                "Do not feel ashamed if the amount of charity is small, because to refuse the needy is an act of greater shame.",
                "Silence is the best reply to a fool.",
                "Knowledge enlivens the soul.",
                "The tongue is like a lion; if you let it loose, it will wound someone.",
                "He who knows himself knows his Lord."
        };

        boolean userAns = true;

        while (userAns){
            System.out.println("Pick a number between 1 - 10 to pick one of the quotes, " +
                               "pick 0 if you want random selection," +
                                "Pick -1 if you want to exit");
            int prompt = scanner.nextInt();
            scanner.nextLine();


            try{
                if (prompt == 0){
                    Random random = new Random();
                    int randomNum1 = random.nextInt((10 - 1) + 1) + 1;
                    System.out.println(quotes[randomNum1]);
                } else if (prompt == -1) {
                    userAns = false;

                } else{
                    System.out.println(quotes[prompt]);
                }

            }
            catch (Exception e){
                System.out.println("Sorry that number does not work");
                System.out.println("Would you like to see another quote? yes/no");
                String prompt2 = scanner.nextLine();
                if(prompt2.equalsIgnoreCase("no")){
                    userAns = false;
                    System.out.println("the program has terminated. ");
                }
            }





        }



}}
