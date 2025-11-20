import java.util.Scanner;

public class DataRunner {
 public static void main(String[] args) {
   UserStory info = new UserStory("PlayType.txt", "IsRush.txt", "IsIncomplete.txt", "IsTouchdown.txt", "IsFumble.txt", "IsInterception.txt");
   System.out.println(info);

   // This calls the method we created to get the touchdown rate.
   double percent = info.getSuccessRate();
   System.out.println("The touchdown rate is " + (percent * 100) + "%");

   // This calls the method we created to get the amount of Kickoffs used.
   int KO = info.countKickOffs();
   System.out.println("The amount of Kickoffs used is " + KO);
 
 } 
}