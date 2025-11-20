import java.util.Scanner;

 public class UserStory {

private Play[] plays;

  // This allows us to get the information from the .txt files.
public UserStory(String playTypeFile, String isRushFile, String isIncompleteFile, String isTouchdownFile, String isFumbleFile, String isInterceptionFile){
  this.plays = createPlays(playTypeFile, isRushFile, isIncompleteFile, isTouchdownFile, isFumbleFile, isInterceptionFile);
}

   //This creates the Arrays and scans through them getting the values.
public Play[] createPlays(String playTypeFile, String isRushFile, String isIncompleteFile, String isTouchdownFile, String isFumbleFile, String isInterceptionFile) {
  String[] playType = FileReader.toStringArray(playTypeFile);
  int[] isRush = FileReader.toIntArray(isRushFile);
  int[] isIncomplete = FileReader.toIntArray(isIncompleteFile);
  int[] isTouchdown = FileReader.toIntArray(isTouchdownFile);
  int[] isFumble = FileReader.toIntArray(isFumbleFile);
  int[] isInterception = FileReader.toIntArray(isInterceptionFile);
     Play[] playsArray = new Play[playType.length];
     for(int i = 0; i < playType.length; i++) {
       playsArray[i] = new Play(playType[i], isRush[i], isIncomplete[i], isTouchdown[i], isFumble[i], isInterception[i]);
     }
     return playsArray;
   }
  

   // This prints out the first 50 rows of data 
 public String toString() {
    String result = "First 50 plays:\n";
    for (int i = 0; i < 50; i++) {
      result += plays[i] + "\n";
    }
    return result;
  }


  //This method allows us to count touchdowns.

  public int countTouchdown() {
    int tdCount = 0;
    for (int i = 0; i < plays.length; i++) {
      if (plays[i].getIsTouchdown() == 1) {
        tdCount++;
      }
    }
    return tdCount;
  }
   // This method counts the Kickoffs that were used in our data.

   public int countKickOffs() {
int koCount = 0;
     for (int i = 0; i < plays.length; i++) {
       if (plays[i].getPlayType().equals("KICK OFF")) {
         koCount++;  
       }
     }
     return koCount;
   }
     // Create a variable to count the number of Kick Offs
   
     // Traverse the plays array

     // Get the current play's playType 

     // Check if the current play's playType is "KICK OFF"

     // If true, increate the count variable

     // Return the count
     
   
   

//This method calculates the success rate of certain data files.
public double getSuccessRate() {
    double count = countTouchdown();
    return count / plays.length;
}




 }