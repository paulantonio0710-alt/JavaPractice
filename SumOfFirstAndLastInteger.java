import java.util.Scanner;
public class SumOfFirstAndLastInteger{
  public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    System.out.print("Enter number: ");
    int number = input.nextInt();
    int savedNumber = number;
    int lastDigit = number % 10;
    int firstDigit;
    for(; number > 10; number/=10){
      
    }
    firstDigit = number;
    System.out.printf("Sum of %d and %d in %d is %d.%n", firstDigit, lastDigit, savedNumber, firstDigit + lastDigit);
  }
}
