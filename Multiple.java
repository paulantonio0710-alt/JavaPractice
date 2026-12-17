import java.util.Scanner;
public class Multiple{
  public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    System.out.print("Enter first integer: ");
    int numOne = input.nextInt();
    System.out.print("Enter second integer: ");
    int numTwo = input.nextInt();
    if(numOne % numTwo == 0){
      System.out.printf("%d is a multiple of %d.%n%d divided by %d is %d.%n", numOne, numTwo, numOne, numTwo, numOne / numTwo);
    }else{
      System.out.printf("%d is not a multiple of %d.%n%d divided by %d is %.2f.%n", numOne, numTwo, numOne, numTwo, (double)numOne / (double)numTwo);
    }
  }
}
