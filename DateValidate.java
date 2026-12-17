import java.util.Scanner;
public class DateValidate{
  public static boolean isLeapYear(int year){
    boolean isLeap = false;
    if((year % 4 == 0 && year % 100 != 0) || year % 400 == 0){
        isLeap = true;
    }
    return isLeap;
  }
  public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    System.out.print("Enter day: ");
    int day = input.nextInt();
    System.out.print("Enter month: ");
    int month = input.nextInt();
    System.out.print("Enter year: ");
    int year = input.nextInt();
      if(year >= 1 && year <= 2026){
        if(month >= 1 && month <= 12){
          if(month == 2){
            if(day >= 1 && day <= 29){
               if(day == 29){
                  if(isLeapYear(year)){
                    System.out.println("Valid date");
                  }else{
                    System.out.println("Invalid day");
                  }
              }else{
                System.out.println("Valid date.");
              }
            }else{
              System.out.println("Invalid day!");
            }
          }else if(month == 9 || month == 4 || month == 6 || month == 11){
            if(day >= 1 && day <= 30){
              System.out.println("Valid date.");
            }else{
              System.out.println("Invalid day.");
            }
          }else{
            if(day >= 1 && day <= 31){
              System.out.println("Valid date.");
            }else{
              System.out.println("Invalid day.");
            }
          }
        }else{
          System.out.println("Invalid month.");
        }
      }else{
        System.out.println("Invalid year.");
      }
    }
  }
