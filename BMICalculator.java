import java.util.Scanner;
public class BMICalculator{
  public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    System.out.print("Enter weight (kg): ");
    double weight = input.nextDouble();
    while(weight < 24.497 || weight > 453.492){
      System.out.printf("Please enter a weight between 24.497 kgs and 453.492 kgs: ");
      weight = input.nextDouble();
    }
    System.out.print("Enter height (meters): ");
    double height = input.nextDouble();
    while(height < 0.9144 || height > 2.7178){
      System.out.printf("Please enter a height between 0.9144 meters and 2.7178 meters: ");
      height = input.nextDouble();
    }
    double bmi = weight / (height * height);
    if(bmi < 18.5){
      System.out.printf("Your BMI is %.2f.%nYou are considered underweight.%n", bmi);
    }else if(bmi >= 18.5 && bmi <= 24.9){
      System.out.printf("Your BMI is %.2f.%nYour weight is considered normal.%n", bmi);
    }else if(bmi >= 25 && bmi <= 29.9){
      System.out.printf("Your BMI is %.2f.%nYou are considered overweight.%n", bmi);
    } else{
      System.out.printf("Your BMI is %.2f.%nYou are obese.%n", bmi);
    }
  }
}
