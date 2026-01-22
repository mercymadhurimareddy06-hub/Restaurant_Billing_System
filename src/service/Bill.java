package service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.stream.Collectors;

import customexception.DishRemovalException;
import customexception.DuplicateDishException;
import model.Dish;

public class Bill {

    private final int order_no; // We r declaring final because order_no shouldn't change
    private LocalDate date;
    private LocalTime time;
    private List<Dish> dishes;

    public Bill(int order_no, LocalDate date, LocalTime time) {
        if (date.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Past date not allowed");
        }
        this.order_no = order_no;
        this.date = date;
        this.time = time;
        this.dishes = new ArrayList<>();
    }
    // We are generating Getters() methods 
    public int getOrderNo() {
        return order_no;
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalTime getTime() {
        return time;
    }

    public List<Dish> getDishes() {
        return dishes;
    }


    // 1)ADDING DISH –  Here we are preventing duplicates too
    public void addDish(Dish dish) throws DuplicateDishException {
        boolean exists = dishes.stream()
                .anyMatch(d -> d.getName().equalsIgnoreCase(dish.getName()));  // Here dish.getName() is the dish the user is trying to add 
                                                                               // whereas d.getName() is the dish whuch is already present in the bill
        if (exists) {
            throw new DuplicateDishException("Dish already added!");
        }
        dishes.add(dish);
        System.out.println(dish.getName() + " added successfully.");
    }

    // 2)REMOVE DISH – (Confirmation + Exception Handling is also taken care  here )
    public void removeDish(String name, Scanner sc) throws DishRemovalException {
        Optional<Dish> dishOpt = 
        		dishes.stream()
                .filter(d -> d.getName().equalsIgnoreCase(name))
                .findFirst();

        if (dishOpt.isEmpty()) {
            throw new DishRemovalException("Dish not found!");
        }

        System.out.print("Are you sure to remove (yes/no)? ");
        String choice = sc.next();

        if (choice.equalsIgnoreCase("yes")) {
            dishes.remove(dishOpt.get());
            System.out.println("Dish removed.");
        } else {
            throw new DishRemovalException("Removal is cancelled by user.");
        }
    }

    // SEARCH Operation on Dishes using STREAMS
    public List<Dish> searchDish(String name) {
        return dishes.stream()
                .filter(d -> d.getName().equalsIgnoreCase(name))
                .collect(Collectors.toList());
    }

    // Sorting By Price
    public void sortByPrice() {
        dishes.sort(Comparator.comparing(Dish::getPrice));  //In Bill Generated , The dishes are displayed in increasing order  
    }

    // Calculation of Total 
    public double calculateTotal() {
        double total = 0;
        for (Dish d : dishes) {
            total += d.getPrice();
        }
        return total;
    }
    public void generateBill() {
        System.out.println("*******************************************");
        System.out.println("Date: " + date);
        System.out.println("Time: " + time);
        System.out.println("Order_no: " + order_no);
        System.out.println("-------------------------------------------");

        for (Dish d : dishes) {
            System.out.println(d);
        }

        double total = calculateTotal();
        double gst = total * 0.10;

        System.out.println("-------------------------------------------");
        System.out.println("Total: " + total);
        System.out.println("SGST 5%");
        System.out.println("CGST 5%");
        System.out.println("TOTAL PAYABLE: " + (total + gst));
        System.out.println("*******************************************");
    }

}

