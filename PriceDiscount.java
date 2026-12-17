import java.util.Scanner;
public class PriceDiscount{
  public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    System.out.print("Enter full price for the product: ");
    int price = input.nextInt();
    System.out.print("Enter the percentage of discount given on product: ");
    double discount = input.nextDouble();
    double discountPrice = discount / 100 * price;
    System.out.printf("The price you'll pay after removing a %.2f%% discount on %,d is %,.2f. %n", discount, price, price - discountPrice);
  } 
}
