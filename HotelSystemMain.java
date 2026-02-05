import java.util.Scanner;
public class HotelSystemMain{
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    HotelManager manager = new HotelManager();

    System.out.println(" Welcome to the Hotel Reservation System");

    while(true){
      System.out.println("\n1. View Available Rooms");
      System.out.println("2. Book a Room");
      System.out.println("3. Cancel Reservation");
      System.out.println("4. View Booking History");
      System.out.println("5. Exit");
      System.out.print("Choose an option: ");

      int choice = sc.nextInt();

      switch(choice){
      case 1:
        manager.showAvailableRooms();
        break;
      case 2:
        System.out.println("Enter Room Number: ");
        int roomNum = sc.nextInt();
        System.out.println("Enter Guest Name: ");
        sc.nextLine();

        String name = sc.nextLine();
        manager.bookRoom(roomNum , name);
        break;
      case 3:
        System.out.println("Enter Room Number to Cancel: ");
        int cancelNum = sc.nextInt();
        manager.cancelBooking(cancelNum);
        break;  
      case 4:
        manager.viewBookings();
        break;
      case 5:
        System.out.println("Exiting System...");
        return;
      default:
        System.out.println("Invalid option.");

      }
    }

  }
}
