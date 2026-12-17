import java.util.Scanner;
public class NumberOperations{
  public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    System.out.print("Enter first Integer: ");
    int numOne = input.nextInt();
    System.out.print("Enter second Integer: ");
    int numTwo = input.nextInt();
    if(numOne >= 0 && numTwo >= 0){
      System.out.printf("Sum of %d and %d is %d. %n", numOne, numTwo, numOne + numTwo);
    }else if(numOne < 0 && numTwo < 0){
      System.out.printf("Product of %d and %d is %d. %n", numOne, numTwo, numOne * numTwo);
    }else{
      if(numTwo > numOne){
        System.out.printf("%d minus %d is %d.%n", numTwo, numOne, numTwo - numOne);
      }else{
        System.out.printf("%d minus %d is %d.%n", numOne, numTwo, numOne - numTwo);
      }
    }
  }
}
