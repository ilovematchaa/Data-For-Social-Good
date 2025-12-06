import java.util.Scanner;

public class DataRunner {
  public static void main(String[] args) {

    UserStory us = new UserStory("teams.txt", "pointsBefore.txt", "pointsAfter.txt");
    
    // To print largest point increase
    System.out.println("Team with biggest point increase: " + us.getBiggestIncrease());

  }
}