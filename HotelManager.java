import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;


public class HotelManager{
  public ArrayList<Room> rooms;
  public ArrayList<String> bookings;

  public HotelManager(){
    rooms = new ArrayList<>();
    bookings = new ArrayList<>();
    initializeRooms();

  }

  public void initializeRooms(){
    rooms.add(new StandardRoom(101));
    rooms.add(new StandardRoom(102));
    rooms.add(new DeluxeRoom(201, false));
    rooms.add(new DeluxeRoom(202, true)); //  Sea View -> true
  }
  
  public void showAvailableRooms(){
    System.out.println("\n--- Available Rooms ---");
    for(Room r : rooms){
      if(r.isAvailable()){
        System.out.println(r.getRoomDetails());
      }
    }
  }

  public void bookRoom(int roomNumber , String guestName){
    for (Room r : rooms){
      if (r.getRoomNumber() == roomNumber){
        if (r.isAvailable()){
            r.setAvailable(false);

            String bookingDetail = "Guest: " + guestName + " | Room: " + roomNumber + " | Price: $" + r.pricePerNight;
            bookings.add(bookingDetail);

            System.out.println(" Success! Room " + roomNumber + " booked for " + guestName);
            saveBookingsToFile(); // Autosave on booking
            return;
        } 

        else{
          System.out.println(" Error: Room " + roomNumber + " is already occupied.");
          return;
        }
      }
  }
  System.out.println(" Error: Room not found.");
  }




  public void cancelBooking(int roomNumber){
    for (Room r : rooms) {
      if (r.getRoomNumber() == roomNumber){
        if (!r.isAvailable()) {
          r.setAvailable(true);
          System.out.println(" Reservation for Room " + roomNumber + " cancelled.");
          return;
        } 

        else {
          System.out.println(" This room is not currently booked.");
          return;
        }
      }
    }

    System.out.println(" Room not found.");
  }

  public void saveBookingsToFile(){
    try (FileWriter writer = new FileWriter("bookings.txt", true)){ 

        if (!bookings.isEmpty()) {
            writer.write(bookings.get(bookings.size() - 1) + "\n");
        }
      } 

        catch (IOException e) {
            System.out.println("Error saving to file: " + e.getMessage());
      }
  }

  public void viewBookings(){
    System.out.println("'\n--- Current Session Bookings ---");
    for(String b : bookings){
      System.out.println(b);
    }
  }
}


  

