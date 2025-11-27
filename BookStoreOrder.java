package java_study;
import java.util.Scanner;
public class BookStoreOrder {
    public static void main(String[] args) {
    	 Scanner sc = new Scanner(System.in);
        int numberOfBooks = 3;
        int pricePerBook = 275;
        int discountPercentInt = 10;

        double totalAmount = (double) (numberOfBooks * pricePerBook);  
        double discountPercent = (double) discountPercentInt / 100;    

        double discountAmount = totalAmount * discountPercent;
        double finalBill = totalAmount - discountAmount;

        System.out.println("Number of Books        : " + numberOfBooks);
        System.out.println("Price per Book         : " + pricePerBook);
        System.out.println("Total Amount           : " + totalAmount);
        System.out.println("Discount               : " + discountPercent);
        System.out.println("Discount Amount        : " + discountAmount);
        System.out.println("Final Bill Amount      : " + finalBill);
        System.out.println("enter the number:");
        int number=sc.nextInt();
        System.out.println("the given number is:" +number);
        sc.close();
    }
}

