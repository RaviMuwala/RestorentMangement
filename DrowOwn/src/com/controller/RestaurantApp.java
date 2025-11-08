package com.controller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Scanner;

import com.Service.OrderService;
import com.Service.PaymentService;
import com.Service.RatingService;
import com.Service.TableService;
import com.dao.OrderDao;
import com.dao.PaymentDao;
import com.dao.RatingDao;
import com.dao.TableDAO;
import com.model.Payment;
import com.model.Rating;
import com.model.RestaurantOrder;
import com.model.RestaurantTable;

public class RestaurantApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // DB Connection
        	Connection con = DriverManager.getConnection(
        		    "jdbc:mysql://localhost:3306/project1", "root", "root"
        		);


            // Services (pass DAO with connection)
            OrderService orderService = new OrderService(new OrderDao());
            PaymentService paymentService = new PaymentService(new PaymentDao());
            RatingService ratingService = new RatingService(new RatingDao());
            TableService tableService = new TableService(new TableDAO());

            int choice;
            do {
                System.out.println("\n--- Restaurant Management ---");
                System.out.println("1. Place Order");
                System.out.println("2. Make Payment");
                System.out.println("3. Give Rating");
                System.out.println("4. Generate Bill");
                System.out.println("5. View Tables");
                System.out.println("6. Exit");

                System.out.print("Enter choice: ");
                choice = sc.nextInt();
                sc.nextLine(); // consume newline

                switch (choice) {
                    case 1: // Place Order
                    	System.out.print("Enter order ID: ");
                        int oId = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Table ID: ");
                        int tableId = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Items: ");
                        String items = sc.nextLine();
                        System.out.print("Enter Amount: ");
                        double amount = sc.nextDouble();

                        RestaurantOrder order = new RestaurantOrder(oId,tableId, items, amount);
                       
                        try {
                            orderService.placeOrder(order);
                            System.out.println("Order placed successfully!");
                        } catch (Exception e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                        break;

                    case 2: // Make Payment
                        System.out.print("Enter Order ID: ");
                        int orderId = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Payment Mode: ");
                        String mode = sc.nextLine();
                        System.out.print("Enter Status (Paid/Pending): ");
                        String status = sc.nextLine();

                        Payment payment = new Payment(0, orderId, mode, status);
                        try {
                            paymentService.makePayment(payment);
                            System.out.println("Payment recorded successfully!");
                        } catch (Exception e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                        break;

                    case 3: // Give Rating
                        System.out.print("Enter Order ID: ");
                        int rOrderId = sc.nextInt();
                        System.out.print("Enter Stars (1-5): ");
                        int stars = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Feedback: ");
                        String feedback = sc.nextLine();

                        Rating rating = new Rating(0, rOrderId, stars, feedback);
                        try {
                            ratingService.giveRating(rating);
                            System.out.println("Thanks for your feedback!");
                        } catch (Exception e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                        break;

                    case 4: // Generate Bill
                        System.out.print("Enter Order ID: ");
                        int bOrderId = sc.nextInt();

                        try {
                            RestaurantOrder bOrder = orderService.getOrderById(bOrderId);
                            Payment bPayment = paymentService.getPaymentByOrderId(bOrderId);

                            if (bOrder != null) {
                                System.out.println("\n----- BILL -----");
                                System.out.println("Order ID: " + bOrder.getOrderId());
                                System.out.println("Table ID: " + bOrder.getTableId());
                                System.out.println("Items: " + bOrder.getItems());
                                System.out.println("Amount: ₹" + bOrder.getAmount());
                                if (bPayment != null) {
                                    System.out.println("Payment Mode: " + bPayment.getMode());
                                    System.out.println("Payment Status: " + bPayment.getStatus());
                                } else {
                                    System.out.println("Payment: Not Paid");
                                }
                                System.out.println("----------------\n");
                            } else {
                                System.out.println("Order not found!");
                            }
                        } catch (Exception e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                        break;

                    case 5: // View Tables
                        try {
                            for (RestaurantTable table : tableService.viewTables()) {
                                System.out.println("Tab le ID: " + table.getTableId() + " | Status: " + table.getStatus());
                            }
                        } catch (Exception e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                        break;

                    case 6:
                        System.out.println("Exiting...");
                        break;

                    default:
                        System.out.println("Invalid choice! Try again.");
                }
            } while (choice != 6);

        } catch (Exception e) {
            System.out.println("Error connecting to DB: " + e.getMessage());
        }
    }
}