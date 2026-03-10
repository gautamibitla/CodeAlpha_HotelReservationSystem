/*
======================================================
Project: Hotel Reservation System
Language: Java
Concepts: OOP, ArrayList, Loops, Conditions
======================================================
 */
import java.util.*;
public class HotelReservation {

    static ArrayList<Room> rooms = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        //create rooms
        rooms.add(new Room(1, "Standard"));
        rooms.add(new Room(2, "Standard"));
        rooms.add(new Room(3, "Deluxe"));
        rooms.add(new Room(4, "Deluxe"));
        rooms.add(new Room(5, "Suite"));

        while (true) {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Room");
            System.out.println("4. View Booking Details");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    viewRooms();
                    break;
                case 2:
                    bookRoom();
                    break;
                case 3:
                    cancelRoom();
                    break;
                case 4:
                    bookingDetails();
                    break;
                case 5:
                    System.exit(0);
                default:

                System.out.println("Invalid choice");
            }
        }
    }

    static void viewRooms(){
        for (Room r : rooms) {
            System.out.println("Room " + r.roomNumber + " (" + r.category + ") - " + (r.isBooked ? "Booked" : "Available"));
        }
    }
    static void bookRoom(){
        System.out.print("Enter room number: ");
        int num = sc.nextInt();
        sc.nextLine();

        for(Room r : rooms ){
            if(r.roomNumber == num){
                if(r.isBooked){
                    System.out.println("Room already booked!");
                    return;
                }

                System.out.print("Enter your name: ");
                r.customerName = sc.nextLine();

                payment(r.category);

                r.isBooked = true;
                System.out.println("Room booked successfully!");
                return;
            }
        }
        System.out.println("Invalid room!");
    }
    static void cancelRoom(){
        System.out.print("Enter room number to cancel: ");
        int num = sc.nextInt();

        for (Room r : rooms){
            if(r.roomNumber == num){
                if(!r.isBooked){
                    System.out.println("Room is not booked");
                    return;
                }
                r.isBooked =false;
                r.customerName = "";
                System.out.println("Booking cancelled!");
                return;
            }
        }
    }
    static void bookingDetails(){
        for(Room r : rooms){
            if(r.isBooked){
                System.out.println("Room " + r.roomNumber + " booked by " + r.customerName);
            }
        }
    }
    static void payment(String category){
        int price;

        if(category.equalsIgnoreCase("Standard"))
            price = 1000;
        else if(category.equalsIgnoreCase("Deluxe"))
            price = 2000;
        else
            price = 3000;

        System.out.println("\n-----Payment Section-----");
        System.out.println("Room Category: " + category);
        System.out.println("Payment Amount: " + price);
        System.out.println("Payment Successful (simulation)");

        }
    }



