package driver;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Scanner;

import customexception.DuplicateDishException;
import jdbc.BillDAO;
import model.Dish;
import service.Bill;

public class Restaurant{

	public static void main(String[] args) {
		   Scanner sc = new Scanner(System.in);
		   
	        List<Dish> menu = List.of(
 
	        			    new Dish(1, "Idli", 30, "Tiffin"),
	        			    new Dish(2, "Dosa", 40, "Tiffin"),
	        			    new Dish(3, "Vada", 35, "Tiffin"),
	        			    new Dish(4, "Poori", 45, "Tiffin"),

	        			    new Dish(5, "Tea", 15, "Beverage"),
	        			    new Dish(6, "Coffee", 20, "Beverage"),
	        			    new Dish(7, "Cold Drink", 25, "Beverage"),

	        			    new Dish(8, "Paneer Curry", 120, "Veg Curry"),
	        			    new Dish(9, "Veg Kadai", 110, "Veg Curry"),

	        			    new Dish(10, "Chicken Curry", 150, "Non-Veg Curry"),
	        			    new Dish(11, "Mutton Curry", 220, "Non-Veg Curry"),
	        			    new Dish(12, "Fish Curry", 180, "Non-Veg Curry"),

	        			    new Dish(13, "Veg Pizza", 180, "Pizza"),
	        			    new Dish(14, "Chicken Pizza", 220, "Pizza"),
	        			    new Dish(15, "Cheese Pizza", 200, "Pizza")

	        );

	        Bill bill = new Bill(101,
	                LocalDate.now(),
	                LocalTime.now().withNano(0));  

	        while (true) {
	        	System.out.println("\n----- MENU CARD -----");
	        	for (Dish d : menu) {
	        	    System.out.println(d.getdId() + ". " + d.getName() + " - " +d.getPrice()+"/-");
	        	}
	        	System.out.println("-------------------");
	        	System.out.println("Choose Option:");
	        	System.out.println();
	            System.out.println("1. Add Dish");
	            System.out.println("2. Remove Dish");
	            System.out.println("3. Generate Bill");
	            System.out.println("4. Exit");

	            int choice = sc.nextInt();
	            try {
	                switch (choice) {
	                    case 1:
	                        System.out.print("Enter dish numbers to add (space separated): ");
	                        sc.nextLine(); 
	                        String input = sc.nextLine(); 

	                        String[] dishNumbers = input.split(" "); // after spilt(" ") it stores as ["1","3"]

	                        for (String num : dishNumbers) {
	                            try {
	                                int dishNo = Integer.parseInt(num.trim());
	                                menu.stream() // Converts menu list into streams 
	                                    .filter(d -> d.getdId() == dishNo)
	                                    .findFirst() //Returns Optional<Dish>
	                                    .ifPresentOrElse( 
	                                        d -> {
	                                            try {
	                                                bill.addDish(d);
	                                            } catch (DuplicateDishException e) {
	                                                System.out.println("Dish is Already Present");
	                                            }
	                                        },
	                                        ()-> System.out.println("Invalid dish number: " + dishNo)
	                                    ); // ifPresentOrElse() requires two lambda expressions

	                            } catch (NumberFormatException e) {
	                                System.out.println("Invalid input: " + num);
	                            }
	                        }
	                        break;

	                    case 2:
	                        System.out.print("Enter dish number(s) to remove: ");
	                        int dishNum = sc.nextInt();

	                        Dish dishToRemove = menu.stream()
	                                .filter(d -> d.getdId() == dishNum)
	                                .findFirst()
	                                .orElse(null);

	                        if (dishToRemove != null) {
	                            bill.removeDish(dishToRemove.getName(), sc);
	                        } else {
	                            System.out.println("Invalid dish number");
	                        }
	                        break;

	                    case 3:
	                        bill.sortByPrice();
	                        bill.generateBill();
	                        BillDAO dao = new BillDAO();
	                        dao.saveBill(bill);

	                        System.out.println("Bill saved successfully.");
	                        return;

	                    case 4:
	                        return;
	                }
	            } catch (Exception e) {
	                System.out.println(e.getMessage());
	            }
	        }
	       
	    }
}


