import java.util.Scanner;

public class Play{

  //This class creates a play with all the files contributing data.
private String playType;
private int isRush;
private int isIncomplete;
private int isTouchdown;
private int isFumble;
private int isInterception;

public Play(String playType, int isRush, int isIncomplete, int isTouchdown, int isFumble, int isInterception){
  this.playType = playType;
  this.isRush = isRush;
  this.isIncomplete = isIncomplete;
  this.isTouchdown = isTouchdown;
  this.isFumble = isFumble;
  this.isInterception = isInterception;
}
  //We can use these constructors to later make our methods.
public String getPlayType(){
  return playType;
}
public int getIsRush(){
  return isRush;
}
public int getIsIncomplete(){
  return isIncomplete;
}
  public int getIsTouchdown(){
    return isTouchdown;
  }
public int getIsFumble(){
  return isFumble;
}
  public int getIsInterception(){
    return isInterception;
  }
  //This prints out all of our data.
public String toString(){
  return "Play type: " + playType + " - Is Rush: " + isRush + " - Is Incomplete: " + isIncomplete + " - Is Touchdown: " + isTouchdown + " - Is Fumble: " + isFumble + " - Is Interception: "  + isInterception;
}
  
}