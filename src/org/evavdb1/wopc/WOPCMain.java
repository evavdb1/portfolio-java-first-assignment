package org.evavdb1.wopc;
import java.util.Random;
import java.util.Scanner;

public class WOPCMain {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Random random = new Random();

        System.out.println("\n-----------------Exercise 1: if/else-----------------");
        System.out.println("\nHi peacelord, pick your username! You have 3 attempts. Don't be annoying");

        String nope01 = "gorilla";
        String nope02 = "gori";
        String nope03 = "harambe";

        int tries = 1;

        while (tries <= 3) {
            System.out.print("Pick a name, this is attempt # " + tries + ": ");
            String name = input.nextLine();
            String formatted = name.toLowerCase();

            if (formatted.contains(nope01) || formatted.contains(nope02) || formatted.contains(nope03)) {
                System.out.println("No way Jose, cannot use that in your username.");

                if (tries == 3) {
                    System.out.println("I'm annoyed, no entry for you. Go play with a gorilla");
                    return;
                }

                tries++;
            } else {
                System.out.println("Great choice " + name + "! Welcome.");
                break;
            }
        }


        System.out.println("\n-----------------Exercise 2: do/while + if-----------------");
        System.out.print("\nHow many points do you currently have?: ");
        int giftsAvailable = input.nextInt();
        System.out.print("What is the current ranking of your favorite Shop?: ");
        int shopRanking = input.nextInt();

        do {
            if (shopRanking >= 20) {
                System.out.println("Your fav shop has reached the maximum FriendShip Rank #" + shopRanking + ". No donation possible.");
                break;
            }

            if (giftsAvailable <= 0) {
                System.out.println("You don't have enough points to donate");
                break;
            }

            int pointsToGive = 1;
            if ((shopRanking + 1) % 5 == 0) {
                pointsToGive = 2;
            }

            if (shopRanking + pointsToGive > 20) {
                pointsToGive = 20 - shopRanking;
            }

            System.out.println("\nLet's donate!");

            shopRanking += pointsToGive;
            giftsAvailable--;

            System.out.println(pointsToGive + " gifts donated. " +
                        "You have " + giftsAvailable + " gifts left. " +
                        "Your favorite shop has reached rank #" + shopRanking);

        } while (shopRanking <20 && giftsAvailable > 0);


        System.out.println("\n-----------------Exercise 3: switch/case + for-----------------");
        System.out.println("\nMeet monsters * Get stronger");
        System.out.println();

        int totalPoints = 0;
        int totalMonsters = 0;

        for (int x = 1; x <= 10; x++) {
            int monsterPoints = random.nextInt(4)+1;

            switch (monsterPoints) {
                case 1:
                    System.out.println("Ignore monster #" + x + "! only one point...");
                    break;
                case 2:
                case 3:
                    totalPoints += monsterPoints;
                    totalMonsters++;
                    System.out.println("Monster #" + x + " is beat. Adding " + monsterPoints + " points.");
                    break;
                default:
                    System.out.println("#"+ x +" not a monster. Hold your fire");
                    break;
            }
            System.out.println("Total points: " +  totalPoints);

            if (totalPoints >= 15) {
                System.out.println("\nLEVEL UP! You reached " + totalPoints + " points and killed " + totalMonsters + " Monsters.");
                break;
            }
        }

        if (totalPoints < 15) {
            System.out.println("\nOh, you didn't make it to the next level and no more monsters. Better luck next time!");
        }


        System.out.println("\n-----------------Exercise 4: do/while + if/else-----------------");
        int credits = 17;   // your credits
        int balance = 22;     // your money
        String choice;

        System.out.println("\nWelcome to the LootBox Event! win the FriendShip Crown!");
        System.out.println("One roll of the dice costs 3 credits.");

        do {
            System.out.println("\nCurrent credits: " + credits + ", balance: €" + balance);

            if (balance >= 5) {
                System.out.print("\nWanna buy extra Credits? 20 credits for 5 EURO?? y/n :");
                choice = input.nextLine();

                if (choice.equalsIgnoreCase("y")) {
                    balance -= 5;
                    credits += 20;
                    System.out.println("\nYou now have " + credits + " credits, balance €" + balance);
                }
            }

            credits = gamePlay(input, credits);

        } while (credits >= 3);

        System.out.println("\n*** See you next time! ***");

    }


    // helper method exercise 4
    public static int gamePlay(Scanner input, int credits) {
        Random random = new Random();
        String answer;

        do {
            System.out.print("\nWanna find the FriendShip Crown? 3 credits to play...  y/n: ");
            answer = input.nextLine();

            if (!answer.equalsIgnoreCase("y")) {
                System.out.println("\nGoodbye!");
                return 0;
            }

            credits -= 3;
            int dice = random.nextInt(20) + 1;
            System.out.println("\nThe dice say " + dice);

            if (dice == 13) {
                System.out.println("You WON the FriendShip Crown! Congratulations. Game on Peacelord...");
                break;
            } else if (dice == 7) {
                System.out.println("You WON two extra credits! Congratulations. Keep chasing that FriendShip Crown.");
                credits += 2;
            } else {
                System.out.println("too bad, no luck this time. Try Again Peacelord!");
            }

            System.out.println("\nYou end up with " + credits + " credits.");

        } while (credits >= 3);
            System.out.println("\nAdieu!");
            return credits;
    }

}
