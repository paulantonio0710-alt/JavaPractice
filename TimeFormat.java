import java.util.Scanner;
public class TimeFormat{
  public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    System.out.print("Enter number of hours: ");
    int hours = input.nextInt();
    System.out.print("Enter number of minutes: ");
    int minutes = input.nextInt();
    for(; minutes >= 60; minutes -= 60){
      hours += 1;
    }
    if(hours > 12 && < 24){
      System.out.printf("The time is %d:%d pm.%n", hours, minutes);
    }
    else{
      System.out.printf("The time is %d:%d am.%n", hours, minutes);
    }
  }
}
